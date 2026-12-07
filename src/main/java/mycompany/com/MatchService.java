/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mycompany.com.campuslostandfound;

/**
 *
 * @author Lenovo
 */


import java.util.ArrayList;
import java.util.List;

public class MatchService {
    public double calculateScore(LostItem lost, FoundItem found) {
        double score = 0;

        if (lost.getItemType().equalsIgnoreCase(found.getItemType())) {
            score += 45;
        }

        if (lost.getColor().equalsIgnoreCase(found.getColor())) {
            score += 30;
        }

        if (lost.getLocation().equalsIgnoreCase(found.getLocation())) {
            score += 25;
        }

        return score;
    }

    public List<Match> findMatches(
            LostItem lost, List<FoundItem> foundReports) {

        List<Match> matches = new ArrayList<>();

        for (FoundItem found : foundReports) {
            if (!found.isReturned()) {
                double score = calculateScore(lost, found);

                if (score >= 25) {
                    matches.add(new Match(lost, found, score));
                }
            }
        }

        return matches;
    }
}
