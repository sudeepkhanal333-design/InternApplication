package com.example.internapplication;

import com.example.internapplication.data.UserStore;

import org.junit.Test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class UserStoreTest {

    @Test
    public void validEmailsAreAccepted() {
        assertTrue(UserStore.isValidEmail("student@example.com"));
        assertTrue(UserStore.isValidEmail("demo@intern.np"));
        assertTrue(UserStore.isValidEmail("first.last+tag@mail.co.uk"));
    }

    @Test
    public void invalidEmailsAreRejected() {
        assertFalse(UserStore.isValidEmail(""));
        assertFalse(UserStore.isValidEmail("student"));
        assertFalse(UserStore.isValidEmail("student@"));
        assertFalse(UserStore.isValidEmail("@example.com"));
        assertFalse(UserStore.isValidEmail("student@example"));
        assertFalse(UserStore.isValidEmail("two words@example.com"));
    }
}
