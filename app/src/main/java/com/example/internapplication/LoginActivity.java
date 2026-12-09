package com.example.internapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;

import com.example.internapplication.Model.User;
import com.example.internapplication.data.UserStore;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import java.util.Locale;

public class LoginActivity extends BaseActivity {

    private UserStore userStore;
    private TextInputLayout tilEmail;
    private TextInputLayout tilPassword;
    private TextInputEditText etEmail;
    private TextInputEditText etPassword;

    private final ActivityResultLauncher<Intent> registerLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    String email = result.getData().getStringExtra(RegisterActivity.EXTRA_EMAIL);
                    if (email != null) {
                        etEmail.setText(email);
                        etEmail.setSelection(email.length());
                    }
                    etPassword.setText("");
                    etPassword.requestFocus();
                    Toast.makeText(this, R.string.register_success, Toast.LENGTH_LONG).show();
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        applySystemBarInsets(R.id.root);

        userStore = new UserStore(this);

        tilEmail = findViewById(R.id.tilEmail);
        tilPassword = findViewById(R.id.tilPassword);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);

        String remembered = userStore.getRememberedEmail();
        if (!remembered.isEmpty()) {
            etEmail.setText(remembered);
        }

        MaterialButton btnLogin = findViewById(R.id.btnLogin);
        btnLogin.setOnClickListener(v -> attemptLogin());

        MaterialButton btnRegister = findViewById(R.id.btnRegister);
        btnRegister.setOnClickListener(v ->
                registerLauncher.launch(new Intent(this, RegisterActivity.class)));

        TextView demoHint = findViewById(R.id.tvDemoHint);
        demoHint.setOnClickListener(v -> {
            etEmail.setText(UserStore.DEMO_EMAIL);
            etPassword.setText(UserStore.DEMO_PASSWORD);
            attemptLogin();
        });
    }

    private void attemptLogin() {
        tilEmail.setError(null);
        tilPassword.setError(null);

        String email = valueOf(etEmail).trim().toLowerCase(Locale.ROOT);
        String password = valueOf(etPassword);

        if (email.isEmpty()) {
            tilEmail.setError(getString(R.string.error_email_required));
            etEmail.requestFocus();
            return;
        }
        if (!UserStore.isValidEmail(email)) {
            tilEmail.setError(getString(R.string.error_email_invalid));
            etEmail.requestFocus();
            return;
        }
        if (password.isEmpty()) {
            tilPassword.setError(getString(R.string.error_password_required));
            etPassword.requestFocus();
            return;
        }

        User user = userStore.authenticate(email, password);
        if (user == null) {
            tilPassword.setError(getString(R.string.error_login_failed));
            Toast.makeText(this, R.string.error_login_failed, Toast.LENGTH_SHORT).show();
            return;
        }

        userStore.rememberEmail(email);
        Toast.makeText(this, getString(R.string.welcome_user, user.getFirstName()),
                Toast.LENGTH_SHORT).show();

        Intent intent = new Intent(this, HomeActivity.class);
        intent.putExtra(HomeActivity.EXTRA_USER_NAME, user.getDisplayName());
        intent.putExtra(HomeActivity.EXTRA_USER_EMAIL, user.getEmail());
        startActivity(intent);
        finish();
    }

    private static String valueOf(TextInputEditText editText) {
        return editText.getText() == null ? "" : editText.getText().toString();
    }
}
