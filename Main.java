import java.util.Locale;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or

// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final Library library = new Library();

    public static void main(String[] args) {

        int choice = -1;
        while (choice != 0) {
            printMenu();
            choice = readInt("Enter your Choice: ");
            switch (choice) {
                case 1:
                    addOption();
                    break;
                case 2:
                    addMember();
                    break;
                case 3:
                    library.displayItems();
                    break;
                case 4:
                    library.displayMembers();
                    break;
                case 5:
                    borrowOption();
                    break;
                case 6:
                    returnOption();
                    break;
                case 0:
                    System.out.println("Good Bye");
                    break;
                default:
                    System.out.println("Invalid Choice");
            }

        }

    }

    private static void addOption() {
        System.out.println("choose: 1.Book 2.Magazine 3.DVD");
        int type = readInt("inter your type: ");
        if (type < 1 || type > 3) {
            System.out.println("Invalid item type");
            return;
        }
        int id = readInt("inter your Catalogue Id: ");
        if (id <= 0) {
            System.out.println("Id must be positive number.");
            return;
        }
        String title = readText("Enter your Title: ");
        if (title.isBlank()) {
            System.out.println("Title must be not Blank");
            return;
        }
//        System.out.println("type: " + type + "Catalogue Id: " + id + "title: " + title);
        LibraryItem item;
        if (type == 1) {
            String author = readText("inter your Author: ");
            if (author.isBlank()) {
                System.out.println("Author must be not blank");
                return;
            }
            item = new Book(id, title, author);
        } else if (type == 2) {
            int issue = readInt("inter Issue number: ");
            if (issue <= 0) {
                System.out.println("Issue number must be positive");
                return;
            }
            item = new Magazine(id, title, issue);
        } else {
            int minutes = readInt("inter your Minutes: ");
            if (minutes <= 0) {
                System.out.println("Minutes must be positive");
                return;
            }
            item = new DVD(id, title, minutes);

        }
        if (library.addItem(item)) {
            System.out.println("Item Added.");
        }
    }

    private static void returnOption() {
        int memberId = readInt("inter your Id: ");
        int itemId = readInt("inter Item Id: ");
        int lateDays = readInt("inter Late Days: ");
        double fee = library.returnItem(memberId, itemId, lateDays);
        if (fee >= 0) {
            System.out.printf(java.util.Locale.US, "Late Fee: EGP %.2f%n", fee);
        }
    }

    private static void addMember() {
        System.out.println("choose: 1.Student -- 2.Teacher");
        int type = readInt("inter your type: ");
        if (type < 1 || type > 2) {
            System.out.println("Invalid type must be 1 or 2 ");
            return;
        }

        int memberId = readInt("inter your Id: ");
        if (memberId <= 0) {
            System.out.println("invalid Id");
            return;
        }
        String name = readText("Enter your name: ");
        if (name.isBlank()) {
            System.out.println("Invalid name must be not Blank");
            return;
        }
        Member member;
        if (type == 1) {
            int grade = readInt("inter your grade: ");
            if (grade < 1 || grade > 12) {
                System.out.println("Grade must be between 1--12 ");
                return;
            }
            member = new Student(memberId, name, grade);
        } else {
            String depart = readText("inter your depart: ");
            if (depart.isBlank()) {
                System.out.println("Depart must be not Blank");
                return;
            }
            member = new Teacher(memberId, name, depart);
        }
        if (library.registerMember(member)) {
            System.out.println("Register Member Done");
        }
    }


    private static void printMenu() {
        System.out.println();
        System.out.println("1. Add Item");
        System.out.println("2. Register Member");
        System.out.println("3. Display items");
        System.out.println("4. Display Members");
        System.out.println("5. Borrow Item");
        System.out.println("6. Return Item");
        System.out.println("0. Exit");
    }

    private static void borrowOption() {
        int memberId = readInt("inter your Id: ");
        int itemId = readInt("inter item Id: ");
        if (library.borrowItem(memberId, itemId)) {
            System.out.println(" Borrow Successful");
        }
    }

    private static int readInt(String message) {
        while (true) {
            System.out.print(message);
            while (!scanner.hasNextInt()) {
                System.out.println("Invalid Input");
                scanner.next();
                System.out.print(message);
            }
            int value = scanner.nextInt();
            scanner.nextLine();
            return value;
        }
    }

    private static String readText(String message) {
        System.out.print(message);
        return scanner.nextLine().trim();
    }

    public static void searchItem(Library lip, int id) {
        LibraryItem item = lip.findItem(id);
        if (item != null) {
            System.out.println("Found: " + item.getSummary());
        } else {
            System.out.println("Not Found");
        }
    }


}