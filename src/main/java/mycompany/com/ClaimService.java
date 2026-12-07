/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mycompany.com.campuslostandfound;

/**
 *
 * @author Lenovo
 */


public class ClaimService {
    private MatchService matchService;

    public ClaimService() {
        matchService = new MatchService();
    }

    public boolean verifyClaim(
            Student student, LostItem lost, FoundItem found) {

        if (student == null || lost == null || found == null) {
            return false;
        }

        if (!student.getId().equals(lost.getReporter().getId())) {
            return false;
        }

        if (found.isReturned() || lost.getStatus().equals("RESOLVED")) {
            return false;
        }

        double score = matchService.calculateScore(lost, found);
        return score >= 25;
    }

    public void markReturned(FoundItem found) {
        if (found == null) {
            System.out.println("Found item is missing.");
            return;
        }

        found.markReturned();
    }
}
