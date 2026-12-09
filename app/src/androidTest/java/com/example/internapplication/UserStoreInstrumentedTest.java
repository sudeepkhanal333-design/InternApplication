package com.example.internapplication;

import android.content.Context;

import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;

import com.example.internapplication.Model.User;
import com.example.internapplication.data.ApplicationStore;
import com.example.internapplication.data.UserStore;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

@RunWith(AndroidJUnit4.class)
public class UserStoreInstrumentedTest {

    private static final String PREFS = "intern_app_prefs";

    private Context context;
    private UserStore userStore;

    @Before
    public void setUp() {
        context = InstrumentationRegistry.getInstrumentation().getTargetContext();
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
                .edit().clear().commit();
        userStore = new UserStore(context);
    }

    @Test
    public void demoAccountCanLogIn() {
        User demo = userStore.authenticate(UserStore.DEMO_EMAIL, UserStore.DEMO_PASSWORD);
        assertNotNull(demo);
        assertEquals("Demo Student", demo.getDisplayName());
        assertNull(userStore.authenticate(UserStore.DEMO_EMAIL, "wrong-password"));
    }

    @Test
    public void registrationRejectsDuplicatesAndAllowsLogin() {
        assertTrue(userStore.register("Bina", "Sharma", "bina@student.np",
                "9812345678", "Female", "test123"));
        assertFalse(userStore.register("Bina", "Sharma", "BINA@student.np",
                "9812345678", "Female", "test123"));

        User user = userStore.authenticate("BINA@student.np", "test123");
        assertNotNull(user);
        assertEquals("Bina Sharma", user.getDisplayName());
        assertNull(userStore.authenticate("bina@student.np", "bad-password"));
    }

    @Test
    public void applicationsAreSavedPerUser() {
        ApplicationStore applications = new ApplicationStore(context);

        assertFalse(applications.isApplied("bina@student.np", 3));
        assertEquals(0, applications.countApplied("bina@student.np"));

        applications.markApplied("bina@student.np", 3);
        applications.markApplied("bina@student.np", 5);

        assertTrue(applications.isApplied("bina@student.np", 3));
        assertTrue(applications.isApplied("BINA@student.np", 5));
        assertEquals(2, applications.countApplied("bina@student.np"));
        assertFalse(applications.isApplied("other@student.np", 3));
    }
}
