// Package declaration – defines the namespace for this class.
// Helps organize code and avoid naming conflicts with other classes.
package com.example.demo.model;

/**
 * MyClient represents a simple client object with first and last name.
 * This is a basic Java Bean (POJO – Plain Old Java Object).
 * 
 * In a real-world application, this could be an Entity class mapped to a database.
 */
public class MyClient {

    // Private fields to store first and last names.
    // We keep fields private to enforce encapsulation (a core OOP principle).
    private String firstName;
    private String lastName;

    // Default no-argument constructor.
    // Required by frameworks like Spring when deserializing JSON into objects.
    public MyClient() {}

    // Parameterized constructor – allows quick initialization of a client object.
    // Example: new MyClient("Mister", "Bean");
    public MyClient(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    // Getter for firstName.
    // Getters allow read access to private fields from outside this class.
    public String getFirstName() {
        return firstName;
    }

    // Setter for firstName.
    // Setters allow controlled modification of private fields from outside.
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    // Getter for lastName.
    public String getLastName() {
        return lastName;
    }

    // Setter for lastName.
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    // Optional: You could also override toString(), equals(), and hashCode()
    // for better debugging and collection handling.
}


//💡 Key Concepts Illustrated Here:
//Encapsulation: Fields are private and accessed via getters/setters.
//Constructors: Both default (needed for frameworks) and parameterized (for convenience).
//POJO/Java Bean: Simple object with no logic, just data storage.