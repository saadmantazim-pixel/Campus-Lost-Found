/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mycompany.com.campuslostandfound;

/**
 *
 * @author Lenovo
 */


import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class LostAndFoundSystem {
    private List<LostItem> lostReports;
    private List<FoundItem> foundReports;
    private MatchService matchService;
    private ClaimService claimService;
    private ReportFileManager fileManager;
    private int nextId;

    public LostAndFoundSystem() {
        lostReports = new ArrayList<>();
        foundReports = new ArrayList<>();
        matchService = new MatchService();
        claimService = new ClaimService();
        fileManager = new ReportFileManager("data/reports.txt");
        nextId = 1;
    }

    public LostItem submitLostReport(
            Student student,
            String itemType,
            String color,
            String details,
            String lastSeenLocation,
            LocalDate date) {

        LostItem report = new LostItem(
                "L" + nextId,
                itemType,
                color,
                details,
                lastSeenLocation,
                date,
                student
        );

        nextId++;
        lostReports.add(report);
        return report;
    }

    public FoundItem recordFoundItem(
            Staff staff,
            String itemType,
            String color,
            String details,
            String foundLocation,
            LocalDate date,
            String handInLocation) {

        FoundItem report = new FoundItem(
                "F" + nextId,
                itemType,
                color,
                details,
                foundLocation,
                date,
                staff,
                handInLocation
        );

        nextId++;
        foundReports.add(report);
        return report;
    }

    public List<Match> findMatches(LostItem lostItem) {
        return matchService.findMatches(lostItem, foundReports);
    }

    public boolean returnItem(
            Staff staff, Student student, FoundItem foundItem) {

        if (staff == null || student == null || foundItem == null) {
            return false;
        }

        for (LostItem lostItem : lostReports) {
            if (claimService.verifyClaim(student, lostItem, foundItem)) {
                claimService.markReturned(foundItem);
                lostItem.markResolved();
                return true;
            }
        }

        return false;
    }

    public void saveData() throws IOException {
        ReportData data = new ReportData(lostReports, foundReports);
        fileManager.saveReports(data);
    }

    public void loadData() throws IOException {
        ReportData data = fileManager.loadReports();

        lostReports.clear();
        lostReports.addAll(data.getLostReports());

        foundReports.clear();
        foundReports.addAll(data.getFoundReports());

        nextId = lostReports.size() + foundReports.size() + 1;
    }

    public List<LostItem> getLostReports() {
        return new ArrayList<>(lostReports);
    }

    public List<FoundItem> getFoundReports() {
        return new ArrayList<>(foundReports);
    }
}
