/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mycompany.com.campuslostandfound;

/**
 *
 * @author Lenovo
 */


public class Match {
    private LostItem lostItem;
    private FoundItem foundItem;
    private double score;

    public Match(LostItem lostItem, FoundItem foundItem, double score) {
        this.lostItem = lostItem;
        this.foundItem = foundItem;
        this.score = score;
    }

    public LostItem getLostItem() {
        return lostItem;
    }

    public FoundItem getFoundItem() {
        return foundItem;
    }

    public double getScore() {
        return score;
    }

    public String getSummary() {
        return score + "% match: "
                + lostItem.getDescription()
                + " | "
                + foundItem.getDescription();
    }
}
