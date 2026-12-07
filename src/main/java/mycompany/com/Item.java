/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mycompany.com.campuslostandfound;

/**
 *
 * @author Lenovo
 */


import java.time.LocalDate;

public abstract class Item {
    private final String id;
    private final String itemType;
    private final String color;
    private final String description;
    private final String location;
    private final LocalDate date;

    protected Item(String id, String itemType, String color, String description,
                   String location, LocalDate date) {
        this.id = User.requireText(id, "id");
        this.itemType = User.requireText(itemType, "itemType");
        this.color = User.requireText(color, "color");
        this.description = User.requireText(description, "description");
        this.location = User.requireText(location, "location");
        if (date == null) throw new IllegalArgumentException("date must not be null");
        this.date = date;
    }

    public String getId() { return id; }
    public String getItemType() { return itemType; }
    public String getColor() { return color; }
    public String getItemDetails() { return description; }
    public String getLocation() { return location; }
    public LocalDate getDate() { return date; }

    public abstract String getDescription();
}
