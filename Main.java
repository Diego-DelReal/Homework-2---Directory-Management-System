import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        AddressBook book = new AddressBook();

        while (true) {
            System.out.println("\nAddress Book - choose an option:");
            System.out.println("1) Add entry");
            System.out.println("2) Search by name");
            System.out.println("3) List all entries");
            System.out.println("4) Exit");
            System.out.print("Choice: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    System.out.print("Enter name: ");
                    String name = scanner.nextLine().trim();
                    System.out.print("Enter number: ");
                    String number = scanner.nextLine().trim();
                    book.addEntry(name, number);
                    System.out.println("Added: " + name + " - " + number);
                    break;
                case "2":
                    System.out.print("Enter name to search: ");
                    String searchName = scanner.nextLine().trim();
                    int idx = book.findEntryIndex(searchName);
                    if (idx >= 0) {
                        System.out.println("Found at index " + idx + ": " + book.theDirectory.get(idx));
                    } else {
                        System.out.println("No entry found with name: " + searchName);
                    }
                    break;
                case "3":
                    if (book.theDirectory.isEmpty()) {
                        System.out.println("Address book is empty.");
                    } else {
                        System.out.println("Directory entries:");
                        for (int i = 0; i < book.theDirectory.size(); i++) {
                            System.out.println(i + ") " + book.theDirectory.get(i));
                        }
                    }
                    break;
                case "4":
                    System.out.println("Exiting.");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
