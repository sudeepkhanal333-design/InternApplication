package com.example.internapplication.Model;

public class User {

    private final String firstName;
    private final String lastName;
    private final String email;
    private final String phone;
    private final String gender;
    private final String passwordHash;

    public User(String firstName, String lastName, String email,
                String phone, String gender, String passwordHash) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.gender = gender;
        this.passwordHash = passwordHash;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getGender() {
        return gender;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public String getDisplayName() {
        return (firstName + " " + lastName).trim();
    }

    public String getInitials() {
        String first = firstName == null ? "" : firstName.trim();
        String last = lastName == null ? "" : lastName.trim();
        String initials = "";
        if (!first.isEmpty()) {
            initials += first.substring(0, 1);
        }
        if (!last.isEmpty()) {
            initials += last.substring(0, 1);
        }
        return initials.isEmpty() ? "IH" : initials.toUpperCase();
    }
}
