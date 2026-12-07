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

public final class FoundItem extends Item {
    private final Staff recordedBy;
    private final String handInLocation;
    private boolean returned;

    public FoundItem(String id, String itemType, String color, String details,
                     String foundLocation, LocalDate date, Staff recordedBy,
                     String handInLocation) {
        super(id, itemType, color, details, foundLocation, date);

        if (recordedBy == null) {
            throw new IllegalArgumentException("recordedBy must not be null");
        }

        this.recordedBy = recordedBy;
        this.handInLocation = User.requireText(handInLocation, "handInLocation");
        this.returned = false;
    }

    public Staff getRecordedBy() {
        return recordedBy;
    }

    public String getHandInLocation() {
        return handInLocation;
    }

    public boolean isReturned() {
        return returned;
    }

    public void markReturned() {
        if (returned) {
            throw new IllegalStateException("Item has already been returned");
        }

        returned = true;
    }

    @Override
    public String getDescription() {
        return "Found " + getColor() + " " + getItemType()
                + " at " + getLocation()
                + " on " + getDate()
                + "; handed in at " + handInLocation
                + " (report " + getId() + ")";
    }
}
