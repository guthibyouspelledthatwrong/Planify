import java.util.ArrayList;
import java.util.Scanner;

class Subject {
    String name;
    int hours;
    String progress;

    Subject(String name, int hours, String progress) {
        this.name = name;
        this.hours = hours;
        this.progress = progress;
    }
}

public class PLANIFY {

    static ArrayList<Subject> subjects = new ArrayList<>(); // Declare a new ArrayList which only accepts Subject class
                                                            // instances
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out
                .println("                                    Welcome to PLANIFY                                     ");
        System.out
                .println("                        Let's start your plan with a TO-DO List!                          ");
        System.out.println("                                                                                       ");
        while (true) {
            System.out.println(
                    "\n═══════════════════════════     TO-DO LIST SYSTEM      ════════════════════════════════");
            System.out
                    .println("```````````````````````````````````````````````````````````````````````````````````````");
            System.out.println("[1] Add Task");
            System.out.println("[2] View Assignment(s)");
            System.out.println("[3] Edit/Remove Task(s)");
            System.out.println("[4] Mark Task Progress");
            System.out.println("[5] Exit");

            System.out.print("\nEnter an option: "); // Selecting an option
            int option = -1;
            try {
                option = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("\nOut of range. Try again.");
                continue;
            }

            switch (option) { // Select valid case base on the input
                case 1 -> addSubject();
                case 2 -> viewSchedule();
                case 3 -> editRemoveSubject();
                case 4 -> markProgress();
                case 5 -> {
                    System.out.println("Do you want to exit? (Yes or No): ");
                    String action = scanner.nextLine().trim();
                    if (action.equalsIgnoreCase("No")) {
                        System.out.println(
                                "\n                               Welcome back to PLANIFY                                  ");
                        System.out.println(
                                "                        Let's start your plan with a TO-DO List!                          ");
                    } else if (action.equalsIgnoreCase("Yes")) {
                        System.out.println("\nThank you for using PLANIFY! I hope to have you next time. :)");
                        return;
                    } else {
                        System.out.println("Invalid input.");
                    }

                }
                default -> System.out.println("\nInvalid Option. Try again.");
            }
        }
    }

    static void addSubject() {
        System.out.println("\n  +++ Add your PLANify +++  ");
        System.out.print("> Enter a task: ");
        String name = scanner.nextLine().trim();

        if (name.isEmpty()) { // Check if the input is empty, if not: continue to next check, else, end the
                              // method
            System.out.println("\nTask name cannot be empty.");
            return;
        }

        for (Subject s : subjects) { // Checks if subject already exists, if yes: end method
            if (s.name.equalsIgnoreCase(name)) {
                System.out.println("\n> Task already added.");
                return;
            }
        }

        System.out.print("> Enter number of minutes: ");
        int hours;
        try { // Checks first if the input is an integer, else: throw an error and end
            hours = Integer.parseInt(scanner.nextLine()); // if input is not an integer it will throw an exception error
        } catch (NumberFormatException e) { // catch the error and return approriate response to not break the whole
                                            // system.
            System.out.println("\nInvalid input. Try again.\n");
            return;
        }

        System.out.print("> Current progress? (Type 'N' for NOT STARTED and 'O' for ON-GOING): ");
        String progress = scanner.nextLine().trim();

        if (progress.equalsIgnoreCase("N")) {
            progress = "NOT STARTED";
            subjects.add(new Subject(name, hours, progress)); // Add new Subject as progress NOT STARTED
            System.out.println("\nSuccessfully added " + name + "!");
        } else if (progress.equalsIgnoreCase("O")) {
            progress = "ON-GOING";
            subjects.add(new Subject(name, hours, progress)); // Add new Subject as progress ON-GOING
            System.out.println("\nSuccessfully added " + name + "!");
        } else {
            System.out.println("\nInvalid input. Try again.\n");
        }
    }

    static void viewSchedule() {
        System.out.println("\n ** Assignment(s) **");

        if (subjects.isEmpty()) { // Checks if subjects ArrayList is empty, if yes: end the method
            System.out.println("╭─────────────────────────────────────╮");
            System.out.println("|       No task at the moment...     |");
            System.out.println("╰─────────────────────────────────────╯");
            return;
        }

        if (!subjects.isEmpty()) {
            System.out.println("\n* TASKS *");
            System.out.println("╭───────────────────────────────╮");
            System.out.printf("%-15s %-10s %-10s%n", "Tasks", "Minutes", "Progress");
            System.out.println("-----------------------------------");
            for (Subject s : subjects) {
                System.out.printf("%-15s %-10d %-10s%n", s.name, s.hours, s.progress);
            }
            System.out.println("╰───────────────────────────────╯");
        }
    }

    static void editRemoveSubject() {
        System.out.println("\nEdit/Remove Task(s)");
        if (subjects.isEmpty()) {
            System.out.println("\n╭─────────────────────────────────────╮");
            System.out.println("|      No task to edit or remove.     |");
            System.out.println("╰─────────────────────────────────────╯");
            return;
        }

        for (int i = 0; i < subjects.size(); i++) { // for loop to print all existing subjects in the arraylist
            Subject s = subjects.get(i);
            System.out.printf("[%d] %s | Minutes: %d | Progress: %s%n", i + 1, s.name, s.hours, s.progress);
        }

        System.out.print("\nEnter a choice: ");
        int choice;
        try {
            choice = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid task number.");
            return;
        }

        if (choice < 1 || choice > subjects.size()) {
            System.out.println("\nInvalid task number.");
            return;
        }

        Subject selected = subjects.get(choice - 1);
        System.out.print("Type 'E' to edit or 'R' to remove: ");
        String action = scanner.nextLine().trim();

        if (action.equalsIgnoreCase("E")) {
            System.out.print("Enter a new task name: ");
            String newName = scanner.nextLine();
            System.out.print("Enter a new minute: ");
            int newHours;
            try {
                newHours = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input.");
                return;
            }
            selected.name = newName;
            selected.hours = newHours;
            System.out.println("\nSuccessfully edited to " + newName + "!");
        } else if (action.equalsIgnoreCase("R")) {
            subjects.remove(choice - 1);
            System.out.println("\nSuccessfully removed " + selected.name + "!");
        } else {
            System.out.println("\nInvalid option.");
        }
    }

    static void markProgress() {
        System.out.println("\nMark task progress");
        if (subjects.isEmpty()) {
            System.out.println("\nNo task to mark.");
            return;
        }

        for (int i = 0; i < subjects.size(); i++) {
            Subject s = subjects.get(i);
            System.out.printf("[%d] %s | Hours: %s | Current Progress: %s%n", i + 1, s.name, s.hours, s.progress);
        }

        System.out.print("\nEnter a task number to mark: ");
        int choice;
        try {
            choice = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid task number.");
            return;
        }

        if (choice < 1 || choice > subjects.size()) {
            System.out.println("\nInvalid task number.");
            return;
        }

        Subject selected = subjects.get(choice - 1);
        System.out.print("Mark as done? (Type 'D' for DONE,'O' for ON-GOING,'N' for NO.): ");
        String mark = scanner.nextLine().trim();

        if (mark.equalsIgnoreCase("D")) {
            subjects.remove(choice - 1);
            selected.progress = "DONE";
            System.out.println("\nSuccessfully marked " + selected.name + " as DONE!");
        } else if (mark.equalsIgnoreCase("N")) {
            System.out.println("\nNo changes are made.");
        } else if (mark.equalsIgnoreCase("O")) {
            selected.progress = "ON-GOING";
            subjects.add(selected);
            System.out.println("\nSuccessfully marked " + selected.name + " as ON-GOING!");
        } else {
            System.out.println("\nInvalid input.");
        }
    }
}