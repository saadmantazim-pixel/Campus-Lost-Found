/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mycompany.com.campuslostandfound;

/**
 *
 * @author Lenovo
 */


import java.util.List;

public class ReportData {
    private List<LostItem> lostReports;
    private List<FoundItem> foundReports;

    public ReportData(List<LostItem> lostReports, List<FoundItem> foundReports) {
        this.lostReports = lostReports;
        this.foundReports = foundReports;
    }

    public List<LostItem> getLostReports() {
        return lostReports;
    }

    public List<FoundItem> getFoundReports() {
        return foundReports;
    }
}
