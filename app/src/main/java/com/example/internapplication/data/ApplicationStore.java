package com.example.internapplication.data;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/**
 * Keeps track of which internships a user has applied to.
 */
public class ApplicationStore {

    private static final String PREFS_NAME = "intern_app_prefs";
    private static final String KEY_APPLIED_PREFIX = "applied_";

    private final SharedPreferences prefs;

    public ApplicationStore(Context context) {
        this.prefs = context.getApplicationContext()
                .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    public boolean isApplied(String email, int internshipId) {
        return getApplied(email).contains(String.valueOf(internshipId));
    }

    public void markApplied(String email, int internshipId) {
        Set<String> applied = getApplied(email);
        applied.add(String.valueOf(internshipId));
        prefs.edit().putStringSet(keyFor(email), applied).apply();
    }

    public int countApplied(String email) {
        return getApplied(email).size();
    }

    public Set<String> getApplied(String email) {
        Set<String> stored = prefs.getStringSet(keyFor(email), Collections.emptySet());
        return new HashSet<>(stored);
    }

    private static String keyFor(String email) {
        String normalized = email == null ? "" : email.trim().toLowerCase(Locale.ROOT);
        return KEY_APPLIED_PREFIX + normalized;
    }
}
