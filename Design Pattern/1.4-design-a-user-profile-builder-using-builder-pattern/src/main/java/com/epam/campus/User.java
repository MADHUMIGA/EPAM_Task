package com.epam.campus;


/**
 * Represents a User with name, age, address, and contact information.
 * <p>
 * This class uses the Builder Pattern for creating objects with flexible combinations of fields
 * while ensuring validation rules are applied. The object is immutable after creation.
 */
public class User {

    // ----------------------------
    // Fields
    // ----------------------------
    private String name;
    private int age;
    private String address;
    private String contact; // Mobile number or email

    // ----------------------------
    // Constructor
    // ----------------------------
    /**
     * Private constructor used by the UserBuilder to create a User object.
     * All validation should be done in the builder before calling this constructor.
     *
     * @param builder the builder object containing validated field values
     */
    public User(UserBuilder builder) {
        this.name = builder.name;
        this.address = builder.address;
        this.age = builder.age;
        this.contact = builder.contact;
    }

    // ----------------------------
    // Getters
    // ----------------------------
    /** Returns the name of the user. */
    public String getName() {
        return name;
    }

    /** Returns the age of the user. */
    public int getAge() {
        return age;
    }

    /** Returns the address of the user. */
    public String getAddress() {
        return address;
    }

    /** Returns the contact information of the user. */
    public String getContact() {
        return contact;
    }

    // ----------------------------
    // Builder Class
    // ----------------------------
    /**
     * Builder class for creating User instances.
     * <p>
     * Supports flexible object creation with validation of fields.
     * Mandatory fields are passed via constructor. Optional fields can be set using setters.
     */
    public static class UserBuilder {

        // Mandatory fields
        private String name;
        private String contact; // Mobile number or email

        // Optional fields
        private int age;
        private String address;

        // ----------------------------
        // Builder Constructor
        // ----------------------------
        /**
         * Constructor for mandatory fields.
         * All mandatory fields are validated here.
         *
         * @param name    user's name (cannot be null or empty)
         * @param contact user's contact (cannot be null or empty)
         */
        public UserBuilder(String name, String contact) {
            this.name = UserValidator.validateName(name);
            this.contact = UserValidator.validateContact(contact);
        }

        // ----------------------------
        // Optional Field Setters
        // ----------------------------
        /**
         * Sets the age of the user.
         * Validates that age is greater than 0.
         *
         * @param age the age to set
         * @return the same UserBuilder instance for method chaining
         */
        public UserBuilder setAge(int age) {
            this.age = UserValidator.validateAge(age);
            return this;
        }

        /**
         * Sets the address of the user.
         * Validates that address is not null or empty.
         *
         * @param address the address to set
         * @return the same UserBuilder instance for method chaining
         */
        public UserBuilder setAddress(String address) {
            this.address = UserValidator.validateAddress(address).trim();
            return this;
        }

        // ----------------------------
        // Build Method
        // ----------------------------
        /**
         * Builds a User instance using the fields set in the builder.
         *
         * @return a new User object
         */
        public User build() {
            return new User(this);
        }
    }
}
