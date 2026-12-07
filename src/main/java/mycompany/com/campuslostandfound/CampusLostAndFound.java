/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package mycompany.com.campuslostandfound;

/**
 *
 * @author Lenovo
 */
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;
public class CampusLostAndFound {

  




    private static Scanner scanner = new Scanner(System.in);
    private static LostAndFoundSystem system = new LostAndFoundSystem();

    public static void main(String[] args) {
        try {
            system.loadData();
            System.out.println("Saved reports loaded.");
        } catch (IOException e) {
            System.out.println("Could not load saved reports.");
        }

        boolean running = true;

        while (running) {
            showMenu();
            int choice = readNumber("Choose an option: ");

            if (choice == 1) {
                submitLostReport();
            } else if (choice == 2) {
                recordFoundItem();
            } else if (choice == 3) {
                showMatches();
            } else if (choice == 4) {
                returnItem();
            } else if (choice == 0) {
                running = false;
            } else {
                System.out.println("Please choose a number from the menu.");
            }
        }

        scanner.close();
        System.out.println("Goodbye.");
    }

    private static void showMenu() {
        System.out.println();
        System.out.println("Campus Lost and Found");
        System.out.println("1. Report a lost item");
        System.out.println("2. Record a found item");
        System.out.println("3. Find possible matches");
        System.out.println("4. Record an item return");
        System.out.println("0. Exit");
    }

    private static void submitLostReport() {
        System.out.println("Student details:");
        Student student = readStudent();

        System.out.print("Item type: ");
        String itemType = scanner.nextLine();

        System.out.print("Color: ");
        String color = scanner.nextLine();

        System.out.print("Item details: ");
        String details = scanner.nextLine();

        System.out.print("Where was it last seen? ");
        String location = scanner.nextLine();

        LostItem report = system.submitLostReport(
                student, itemType, color, details, location, LocalDate.now()
        );

        saveData();
        System.out.println("Lost report added: " + report.getId());
    }

    private static void recordFoundItem() {
        System.out.println("Staff details:");
        Staff staff = readStaff();

        System.out.print("Item type: ");
        String itemType = scanner.nextLine();

        System.out.print("Color: ");
        String color = scanner.nextLine();

        System.out.print("Item details: ");
        String details = scanner.nextLine();

        System.out.print("Where was it found? ");
        String foundLocation = scanner.nextLine();

        System.out.print("Where was it handed in? ");
        String handInLocation = scanner.nextLine();

        FoundItem report = system.recordFoundItem(
                staff,
                itemType,
                color,
                details,
                foundLocation,
                LocalDate.now(),
                handInLocation
        );

        saveData();
        System.out.println("Found report added: " + report.getId());
    }

    private static void showMatches() {
        List<LostItem> lostReports = system.getLostReports();

        if (lostReports.isEmpty()) {
            System.out.println("There are no lost reports yet.");
            return;
        }

        System.out.println("Lost reports:");
        for (int i = 0; i < lostReports.size(); i++) {
            System.out.println((i + 1) + ". " + lostReports.get(i).getDescription());
        }

        int choice = readNumber("Choose a lost report number: ");
        if (choice < 1 || choice > lostReports.size()) {
            System.out.println("That report number is not on the list.");
            return;
        }

        LostItem lostItem = lostReports.get(choice - 1);
        List<Match> matches = system.findMatches(lostItem);

        if (matches.isEmpty()) {
            System.out.println("No possible matches found.");
            return;
        }

        System.out.println("Possible matches:");
        for (Match match : matches) {
            System.out.println(match.getSummary());
        }
    }

    private static void returnItem() {
        List<FoundItem> foundReports = system.getFoundReports();

        if (foundReports.isEmpty()) {
            System.out.println("There are no found reports yet.");
            return;
        }

        System.out.println("Found reports:");
        for (int i = 0; i < foundReports.size(); i++) {
            System.out.println((i + 1) + ". " + foundReports.get(i).getDescription());
        }

        int choice = readNumber("Choose a found report number: ");
        if (choice < 1 || choice > foundReports.size()) {
            System.out.println("That report number is not on the list.");
            return;
        }

        System.out.println("Staff details:");
        Staff staff = readStaff();

        System.out.println("Student claiming the item:");
        Student student = readStudent();

        FoundItem foundItem = foundReports.get(choice - 1);
        boolean returned = system.returnItem(staff, student, foundItem);

        if (returned) {
            saveData();
            System.out.println("The item return was recorded.");
        } else {
            System.out.println("The claim could not be verified.");
        }
    }

    private static Student readStudent() {
        System.out.print("Student ID: ");
        String id = scanner.nextLine();

        System.out.print("Student name: ");
        String name = scanner.nextLine();

        System.out.print("Student contact: ");
        String contact = scanner.nextLine();

        return new Student(id, name, contact);
    }

    private static Staff readStaff() {
        System.out.print("Staff ID: ");
        String id = scanner.nextLine();

        System.out.print("Staff name: ");
        String name = scanner.nextLine();

        System.out.print("Staff contact: ");
        String contact = scanner.nextLine();

        return new Staff(id, name, contact);
    }

    private static int readNumber(String prompt) {
        while (true) {
            System.out.print(prompt);
            String answer = scanner.nextLine();

            try {
                return Integer.parseInt(answer);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private static void saveData() {
        try {
            system.saveData();
        } catch (IOException e) {
            System.out.println("Could not save the reports.");
        }
    }

}
