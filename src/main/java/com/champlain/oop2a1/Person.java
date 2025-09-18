package com.champlain.oop2a1;
import java.time.LocalDate;

/**
 * Represents a person who may purchase a parking pass.
 * Immutable except for parking pass status.
 */
public class Person {


    private final String name;
    private final LocalDate dob;
    private final String emailAddress;
    private boolean hasParkingPass;

    /**
     * Creates a new Person with validation.
     *
     * @param name         the person's name (not null/blank)
     * @param dob          the person's date of birth (must be strictly in the past)
     * @param emailAddress the person's email (not null/blank; must be valid)
     * @throws IllegalArgumentException if validation fails
     */
    public Person(String name, LocalDate dob, String emailAddress) {
        // name
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or empty.");
        }

        // dob
        if (dob == null) {
            throw new IllegalArgumentException("Date of birth cannot be null.");
        }
        LocalDate today = LocalDate.now();
        if (!dob.isBefore(today)) { // rejects today and any future date
            throw new IllegalArgumentException("Date of birth must be in the past (not today or future).");
        }

        // email
        if (emailAddress == null || emailAddress.trim().isEmpty()) {
            throw new IllegalArgumentException("Email address cannot be null or empty.");
        }
        if (!isValidEmail(emailAddress.trim())) {
            throw new IllegalArgumentException("Invalid email address format.");
        }

        this.name = name.trim();
        this.dob = dob;
        this.emailAddress = emailAddress.trim();
        this.hasParkingPass = false; // default: no pass
    }

    // Getters (immutability = no setters)
    public String getName() {
        return name;
    }

    public LocalDate getDOB() {
        return dob;
    }

    public String getEmailAddress() {
        return emailAddress;
    }

    public boolean isPurchasedParkingPass() {
        return hasParkingPass;
    }

    /**
     * Attempts to purchase a parking pass once.
     *
     * @return true if purchased now; false if already owned
     */
    public boolean purchaseParkingPass() {
        if (hasParkingPass) return false;
        hasParkingPass = true;
        return true;
    }


    /**
     * Very simple email validation without regex.
     * Checks if it has one '@', not first or last, and a '.' after the '@'.
     */
    private boolean isValidEmail(String email) {
        if (email == null || email.isEmpty()) {
            return false;
        }

        int atPos = email.indexOf('@');
        int dotPos = email.lastIndexOf('.');

        // must have '@' and '.'
        if (atPos < 1 || dotPos < atPos + 2 || dotPos >= email.length() - 1) {
            return false;
        }

        return true;
    }

    @Override
    public String toString() {
        return name + " (" + dob + ") - " +
                emailAddress +
                (hasParkingPass ? " [Has Parking Pass]" : " [No Parking Pass]");
    }
}