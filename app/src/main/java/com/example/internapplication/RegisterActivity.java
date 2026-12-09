package com.example.internapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.Toast;

import com.example.internapplication.data.UserStore;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.MaterialAutoCompleteTextView;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import java.util.Locale;

public class RegisterActivity extends BaseActivity {

    public static final String EXTRA_EMAIL = "extra_email";

    private UserStore userStore;

    private TextInputLayout tilFirstName;
    private TextInputLayout tilLastName;
    private TextInputLayout tilEmail;
    private TextInputLayout tilPhone;
    private TextInputLayout tilGender;
    private TextInputLayout tilPassword;

    private TextInputEditText etFirstName;
    private TextInputEditText etLastName;
    private TextInputEditText etEmail;
    private TextInputEditText etPhone;
    private TextInputEditText etPassword;
    private MaterialAutoCompleteTextView etGender;
    private CheckBox cbTerms;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);
        applySystemBarInsets(R.id.root);

        userStore = new UserStore(this);

        tilFirstName = findViewById(R.id.tilFirstName);
        tilLastName = findViewById(R.id.tilLastName);
        tilEmail = findViewById(R.id.tilEmail);
        tilPhone = findViewById(R.id.tilPhone);
        tilGender = findViewById(R.id.tilGender);
        tilPassword = findViewById(R.id.tilPassword);

        etFirstName = findViewById(R.id.etFirstName);
        etLastName = findViewById(R.id.etLastName);
        etEmail = findViewById(R.id.etEmail);
        etPhone = findViewById(R.id.etPhone);
        etPassword = findViewById(R.id.etPassword);
        etGender = findViewById(R.id.etGender);
        cbTerms = findViewById(R.id.cbTerms);

        ArrayAdapter<String> genderAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                getResources().getStringArray(R.array.gender_options));
        etGender.setAdapter(genderAdapter);
        etGender.setOnClickListener(v -> etGender.showDropDown());

        MaterialButton btnRegister = findViewById(R.id.btnRegister);
        btnRegister.setOnClickListener(v -> attemptRegister());

        MaterialButton goLogin = findViewById(R.id.tvGoLogin);
        goLogin.setOnClickListener(v -> finish());
    }

    private void attemptRegister() {
        clearErrors();

        String firstName = valueOf(etFirstName).trim();
        String lastName = valueOf(etLastName).trim();
        String email = valueOf(etEmail).trim().toLowerCase(Locale.ROOT);
        String phone = valueOf(etPhone).trim();
        String gender = etGender.getText() == null ? "" : etGender.getText().toString().trim();
        String password = valueOf(etPassword);

        if (firstName.isEmpty()) {
            tilFirstName.setError(getString(R.string.error_name_required));
            etFirstName.requestFocus();
            return;
        }
        if (lastName.isEmpty()) {
            tilLastName.setError(getString(R.string.error_name_required));
            etLastName.requestFocus();
            return;
        }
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
        if (userStore.findByEmail(email) != null) {
            tilEmail.setError(getString(R.string.error_email_exists));
            etEmail.requestFocus();
            return;
        }
        if (!isValidPhone(phone)) {
            tilPhone.setError(getString(R.string.error_phone_invalid));
            etPhone.requestFocus();
            return;
        }
        if (gender.isEmpty()) {
            tilGender.setError(getString(R.string.error_gender_required));
            etGender.requestFocus();
            return;
        }
        if (password.length() < 6) {
            tilPassword.setError(getString(R.string.error_password_short));
            etPassword.requestFocus();
            return;
        }
        if (!cbTerms.isChecked()) {
            Toast.makeText(this, R.string.error_terms_required, Toast.LENGTH_SHORT).show();
            return;
        }

        if (!userStore.register(firstName, lastName, email, phone, gender, password)) {
            tilEmail.setError(getString(R.string.error_email_exists));
            return;
        }

        userStore.rememberEmail(email);

        Intent data = new Intent();
        data.putExtra(EXTRA_EMAIL, email);
        setResult(RESULT_OK, data);
        finish();
    }

    private void clearErrors() {
        tilFirstName.setError(null);
        tilLastName.setError(null);
        tilEmail.setError(null);
        tilPhone.setError(null);
        tilGender.setError(null);
        tilPassword.setError(null);
    }

    private static boolean isValidPhone(String phone) {
        String digits = phone.replaceAll("[^0-9]", "");
        return digits.length() >= 7 && digits.length() <= 15;
    }

    private static String valueOf(TextInputEditText editText) {
        return editText.getText() == null ? "" : editText.getText().toString();
    }
}
