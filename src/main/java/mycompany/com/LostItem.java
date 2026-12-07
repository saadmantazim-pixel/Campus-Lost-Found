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

public final class LostItem extends Item {
    private final Student reporter;
    private String status;

    public LostItem(String id, String itemType, String color, String details,
                    String lastSeenLocation, LocalDate date, Student reporter) {
        super(id, itemType, color, details, lastSeenLocation, date);

        if (reporter == null) {
            throw new IllegalArgumentException("reporter must not be null");
        }

        this.reporter = reporter;
        this.status = "OPEN";
    }

    public Student getReporter() {
        return reporter;
    }

    public String getStatus() {
        return status;
    }

    public void markResolved() {
        status = "RESOLVED";
    }

    @Override
    public String getDescription() {
        return "Lost " + getColor() + " " + getItemType()
                + " near " + getLocation()
                + " on " + getDate()
                + " (report " + getId() + ")";
    }
}