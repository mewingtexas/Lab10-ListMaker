import java.util.ArrayList;
import java.util.Scanner;

public class ListMaker {
    private static ArrayList<String> list = new ArrayList<>();

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        boolean done = false;

        while (!done) {
            displayMenu();
            String choice = SafeInput.getRegExString(in, "Enter choice", "[AaDdIiPpQq]").toUpperCase();

            switch (choice) {
                case "A":
                    addItem(in);
                    break;
                case "D":
                    deleteItem(in);
                    break;
                case "I":
                    insertItem(in);
                    break;
                case "P":
                    printList();
                    break;
                case "Q":
                    if (SafeInput.getYNconfirm(in, "Are you sure you want to quit?")) {
                        done = true;
                    }
                    break;
            }
        }
        System.out.println("Goodbye!");
    }

    // --- Menu Display ---
    private static void displayMenu() {
        System.out.println("\nCurrent List:");
        printList();
        System.out.println("\nMenu Options:");
        System.out.println("A – Add an item");
        System.out.println("D – Delete an item");
        System.out.println("I – Insert an item");
        System.out.println("P – Print the list");
        System.out.println("Q – Quit");
    }

    // --- Add ---
    private static void addItem(Scanner in) {
        String item = SafeInput.getNonZeroLenString(in, "Enter item to add");
        list.add(item);
        System.out.println("Item added.");
    }

    // --- Delete ---
    private static void deleteItem(Scanner in) {
        if (list.isEmpty()) {
            System.out.println("List is empty. Nothing to delete.");
            return;
        }
        printNumberedList();
        int index = SafeInput.getRangedInt(in, "Enter item number to delete", 1, list.size()) - 1;
        list.remove(index);
        System.out.println("Item deleted.");
    }

    // --- Insert ---
    private static void insertItem(Scanner in) {
        String item = SafeInput.getNonZeroLenString(in, "Enter item to insert");
        int index = SafeInput.getRangedInt(in, "Enter position (1-" + (list.size() + 1) + ")", 1, list.size() + 1) - 1;
        list.add(index, item);
        System.out.println("Item inserted.");
    }

    // --- Print ---
    private static void printList() {
        if (list.isEmpty()) {
            System.out.println("[List is empty]");
        } else {
            for (String item : list) {
                System.out.println(item);
            }
        }
    }

    // --- Numbered Print (for delete/insert) ---
    private static void printNumberedList() {
        for (int i = 0; i < list.size(); i++) {
            System.out.println((i + 1) + ". " + list.get(i));
        }
    }
}

