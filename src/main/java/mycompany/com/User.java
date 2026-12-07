/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mycompany.com.campuslostandfound;

/**
 *
 * @author Lenovo
 */


public abstract class User {
    private final String id;
    private final String name;
    private final String contact;

    protected User(String id, String name, String contact) {
        this.id = requireText(id, "id");
        this.name = requireText(name, "name");
        this.contact = requireText(contact, "contact");
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getContact() { return contact; }

    public abstract String getDescription();

    protected static String requireText(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(field + " must not be blank");
        }
        return value.trim();
    }
}

