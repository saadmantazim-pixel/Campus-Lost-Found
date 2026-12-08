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
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ReportFileManager {
    private Path filePath;

    public ReportFileManager(String fileName) {
        filePath = Path.of(fileName);
    }

    public void saveReports(ReportData data) throws IOException {
        List<String> lines = new ArrayList<>();

        for (LostItem item : data.getLostReports()) {
            Student student = item.getReporter();

            String line = "LOST|" + item.getId()
                    + "|" + item.getItemType()
                    + "|" + item.getColor()
                    + "|" + item.getItemDetails()
                    + "|" + item.getLocation()
                    + "|" + item.getDate()
                    + "|" + student.getId()
                    + "|" + student.getName()
                    + "|" + student.getContact()
                    + "|" + item.getStatus();

            lines.add(line);
        }

        for (FoundItem item : data.getFoundReports()) {
            Staff staff = item.getRecordedBy();

            String line = "FOUND|" + item.getId()
                    + "|" + item.getItemType()
                    + "|" + item.getColor()
                    + "|" + item.getItemDetails()
                    + "|" + item.getLocation()
                    + "|" + item.getDate()
                    + "|" + staff.getId()
                    + "|" + staff.getName()
                    + "|" + staff.getContact()
                    + "|" + item.getHandInLocation()
                    + "|" + item.isReturned();

            lines.add(line);
        }

        Path folder = filePath.toAbsolutePath().getParent();
        Files.createDirectories(folder);
        Files.write(filePath, lines, StandardCharsets.UTF_8);
    }

    public ReportData loadReports() throws IOException {
        List<LostItem> lostReports = new ArrayList<>();
        List<FoundItem> foundReports = new ArrayList<>();

        if (!Files.exists(filePath)) {
            return new ReportData(lostReports, foundReports);
        }

        List<String> lines = Files.readAllLines(filePath, StandardCharsets.UTF_8);

        for (String line : lines) {
            String[] parts = line.split("\\|", -1);

            if (parts[0].equals("LOST")) {
                Student student = new Student(parts[7], parts[8], parts[9]);

                LostItem item = new LostItem(
                        parts[1], parts[2], parts[3], parts[4], parts[5],
                        LocalDate.parse(parts[6]), student
                );

                if (parts[10].equals("RESOLVED")) {
                    item.markResolved();
                }

                lostReports.add(item);
            } else if (parts[0].equals("FOUND")) {
                Staff staff = new Staff(parts[7], parts[8], parts[9]);

                FoundItem item = new FoundItem(
                        parts[1], parts[2], parts[3], parts[4], parts[5],
                        LocalDate.parse(parts[6]), staff, parts[10]
                );

                if (parts[11].equals("true")) {
                    item.markReturned();
                }

                foundReports.add(item);
            }
        }

        return new ReportData(lostReports, foundReports);
    }
}
