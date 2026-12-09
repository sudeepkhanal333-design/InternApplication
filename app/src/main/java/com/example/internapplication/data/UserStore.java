package com.example.internapplication.data;

import android.content.Context;
import android.content.SharedPreferences;

import com.example.internapplication.Model.User;

import java.security.SecureRandom;
import java.util.Locale;
import java.util.regex.Pattern;

/**
 * Small local user store backed by SharedPreferences.
 * Passwords are stored as per-user salted SHA-256 hashes, never in plain text.
 */
public class UserStore {

    private static final String PREFS_NAME = "intern_app_prefs";
    private static final String KEY_SEEDED = "seeded_v1";
    private static final String KEY_LAST_EMAIL = "last_email";
    private static final String KEY_USER_PREFIX = "user_";
    private static final String SEPARATOR = "\u001F";

    public static final String DEMO_EMAIL = "demo@intern.np";
    public static final String DEMO_PASSWORD = "demo123";

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");
    private static final SecureRandom RANDOM = new SecureRandom();

    private final SharedPreferences prefs;

    public UserStore(Context context) {
        this.prefs = context.getApplicationContext()
                .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        seedDemoAccount();
    }

    private void seedDemoAccount() {
        if (prefs.getBoolean(KEY_SEEDED, false)) {
            return;
        }
        if (!prefs.contains(keyFor(DEMO_EMAIL))) {
            persist(new User("Demo", "Student", DEMO_EMAIL,
                    "9800000000", "Prefer not to say", hash(DEMO_PASSWORD)));
        }
        prefs.edit().putBoolean(KEY_SEEDED, true).apply();
    }

    /**
     * Creates a new account. Returns false when the email is already registered.
     */
    public boolean register(String firstName, String lastName, String email,
                            String phone, String gender, String password) {
        String normalized = normalizeEmail(email);
        if (prefs.contains(keyFor(normalized))) {
            return false;
        }
        User user = new User(firstName.trim(), lastName.trim(), normalized,
                phone.trim(), gender, hash(password));
        persist(user);
        return true;
    }

    public User authenticate(String email, String password) {
        User user = findByEmail(email);
        if (user == null) {
            return null;
        }
        return passwordMatches(password, user.getPasswordHash()) ? user : null;
    }

    public User findByEmail(String email) {
        String stored = prefs.getString(keyFor(normalizeEmail(email)), null);
        return stored == null ? null : deserialize(stored);
    }

    public void rememberEmail(String email) {
        prefs.edit().putString(KEY_LAST_EMAIL, normalizeEmail(email)).apply();
    }

    public String getRememberedEmail() {
        return prefs.getString(KEY_LAST_EMAIL, "");
    }

    public static boolean isValidEmail(String email) {
        return email != null && EMAIL_PATTERN.matcher(email.trim()).matches();
    }

    private void persist(User user) {
        String serialized = user.getFirstName() + SEPARATOR
                + user.getLastName() + SEPARATOR
                + user.getEmail() + SEPARATOR
                + user.getPhone() + SEPARATOR
                + user.getGender() + SEPARATOR
                + user.getPasswordHash();
        prefs.edit().putString(keyFor(user.getEmail()), serialized).apply();
    }

    private User deserialize(String value) {
        String[] parts = value.split(SEPARATOR, -1);
        if (parts.length < 6) {
            return null;
        }
        return new User(parts[0], parts[1], parts[2], parts[3], parts[4], parts[5]);
    }

    private static String keyFor(String email) {
        return KEY_USER_PREFIX + normalizeEmail(email);
    }

    private static String normalizeEmail(String email) {
        return email == null ? "" : email.trim().toLowerCase(Locale.ROOT);
    }

    private static String hash(String password) {
        String salt = randomSalt();
        return salt + "$" + HashUtils.sha256(salt + password);
    }

    private static boolean passwordMatches(String password, String stored) {
        if (stored == null) {
            return false;
        }
        int separator = stored.indexOf('$');
        if (separator <= 0) {
            return false;
        }
        String salt = stored.substring(0, separator);
        String expected = stored.substring(separator + 1);
        return expected.equals(HashUtils.sha256(salt + password));
    }

    private static String randomSalt() {
        byte[] bytes = new byte[16];
        RANDOM.nextBytes(bytes);
        StringBuilder builder = new StringBuilder(bytes.length * 2);
        for (byte b : bytes) {
            builder.append(String.format("%02x", b));
        }
        return builder.toString();
    }
}
