package com.example.internapplication;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.OnBackPressedCallback;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.internapplication.Model.InternItem;
import com.example.internapplication.data.ApplicationStore;
import com.example.internapplication.data.InternshipRepository;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.textfield.TextInputEditText;

import java.util.Calendar;
import java.util.Locale;

public class HomeActivity extends BaseActivity {

    public static final String EXTRA_USER_NAME = "USER_NAME";
    public static final String EXTRA_USER_EMAIL = "USER_EMAIL";

    private String userEmail;
    private ApplicationStore applicationStore;
    private InternshipAdapter adapter;
    private TextView tvSubtitle;
    private LinearLayout emptyState;
    private RecyclerView recyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);
        applySystemBarInsets(R.id.root);

        userEmail = getIntent().getStringExtra(EXTRA_USER_EMAIL);
        String userName = getIntent().getStringExtra(EXTRA_USER_NAME);

        if (userEmail == null || userEmail.isEmpty()) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }

        applicationStore = new ApplicationStore(this);

        TextView tvGreeting = findViewById(R.id.tvGreeting);
        TextView tvEmail = findViewById(R.id.tvEmail);
        TextView tvUserAvatar = findViewById(R.id.tvUserAvatar);
        tvSubtitle = findViewById(R.id.tvSubtitle);
        emptyState = findViewById(R.id.emptyState);
        recyclerView = findViewById(R.id.rvInterns);

        String displayName = userName == null || userName.trim().isEmpty()
                ? userEmail.substring(0, userEmail.indexOf('@') > 0 ? userEmail.indexOf('@') : userEmail.length())
                : userName;
        String firstName = displayName.contains(" ")
                ? displayName.substring(0, displayName.indexOf(' '))
                : displayName;

        tvGreeting.setText(getString(R.string.greeting_with_name,
                greetingForHour(Calendar.getInstance().get(Calendar.HOUR_OF_DAY)), firstName));
        tvEmail.setText(userEmail);
        tvUserAvatar.setText(initialsOf(displayName));
        tvUserAvatar.getBackground().mutate()
                .setTint(ContextCompat.getColor(this, R.color.brand_primary));

        adapter = new InternshipAdapter(
                InternshipRepository.getAll(),
                userEmail,
                applicationStore,
                this::confirmApply);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);
        updateSubtitle();

        TextInputEditText etSearch = findViewById(R.id.etSearch);
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override
            public void afterTextChanged(Editable s) {
                int visible = adapter.filter(s.toString());
                emptyState.setVisibility(visible == 0 ? View.VISIBLE : View.GONE);
                recyclerView.scrollToPosition(0);
            }
        });

        MaterialButton btnLogout = findViewById(R.id.btnLogout);
        btnLogout.setOnClickListener(v -> logout());

        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                showExitDialog();
            }
        });
    }

    private void confirmApply(InternItem item) {
        new MaterialAlertDialogBuilder(this)
                .setTitle(R.string.apply_dialog_title)
                .setMessage(getString(R.string.apply_dialog_message, item.getCompany()))
                .setPositiveButton(R.string.apply_dialog_confirm, (dialog, which) -> {
                    applicationStore.markApplied(userEmail, item.getId());
                    adapter.refreshApplied(item.getId());
                    updateSubtitle();
                    Toast.makeText(this, R.string.applied_success, Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton(R.string.cancel, null)
                .show();
    }

    private void updateSubtitle() {
        tvSubtitle.setText(getString(R.string.openings_count,
                adapter.getAllCount(), applicationStore.countApplied(userEmail)));
    }

    private void logout() {
        Intent intent = new Intent(this, LoginActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
    }

    private void showExitDialog() {
        new MaterialAlertDialogBuilder(this)
                .setTitle(R.string.exit_title)
                .setMessage(R.string.exit_message)
                .setPositiveButton(R.string.yes, (dialog, which) -> finish())
                .setNegativeButton(R.string.no, null)
                .show();
    }

    private static String greetingForHour(int hour) {
        if (hour < 12) {
            return "Good morning";
        }
        if (hour < 17) {
            return "Good afternoon";
        }
        return "Good evening";
    }

    private static String initialsOf(String name) {
        String trimmed = name == null ? "" : name.trim();
        if (trimmed.isEmpty()) {
            return "IH";
        }
        String[] parts = trimmed.split("\\s+");
        if (parts.length == 1) {
            return parts[0].substring(0, 1).toUpperCase(Locale.ROOT);
        }
        return (parts[0].substring(0, 1) + parts[1].substring(0, 1))
                .toUpperCase(Locale.ROOT);
    }
}
