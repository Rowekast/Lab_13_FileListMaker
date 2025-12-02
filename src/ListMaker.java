import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;

public class ListMaker {
    static final String MENU_PROMPT = "A - Add D - Delete I - Insert M - Move V - View O - Open S - Save C - Clear Q - Quit";
    static ArrayList<String> lines = new ArrayList<>();
    static Scanner in = new Scanner(System.in);

    static boolean needsToBeSaved = false;
    static String currentFileName = null;

    public static void main(String[] args) {
        String cmd;
        boolean done = false;

        do {
            showList();
            showMenu();

            cmd = SafeInput.getRegexString(in, "Enter Menu choice", "[AaDdIiMmVvOoSsCcQq]").toUpperCase();

            switch (cmd) {
                case "A": addItem(); break;
                case "D": deleteItem(); break;
                case "I": insertItem(); break;
                case "M": moveItem(); break;
                case "V": viewList(); break;
                case "O": openList(); break;
                case "S": saveList(); break;
                case "C": clearList(); break;
                case "Q": quitProgram(); done = true; break;
            }
        } while (!done);
    }

    // ---------- Core Methods ----------
    private static void showList() {
        if (lines.isEmpty()) {
            System.out.println("List is empty");
        } else {
            System.out.println("Current List:");
            for (int i = 0; i < lines.size(); i++) {
                System.out.printf("%3d: %s\n", i, lines.get(i));
            }
        }
    }

    private static void showMenu() {
        System.out.println("----------------------------------------------");
        System.out.println(MENU_PROMPT);
        System.out.println("----------------------------------------------");
    }

    private static void addItem() {
        String item = SafeInput.getNonZeroLenString(in, "Enter item to add: ");
        lines.add(item);
        needsToBeSaved = true;
        System.out.println("Item added.");
    }

    private static void deleteItem() {
        if (lines.isEmpty()) {
            System.out.println("Nothing to delete.");
            return;
        }
        int index = SafeInput.getRangedInt(in, "Enter item number to delete", 0, lines.size() - 1);
        lines.remove(index);
        needsToBeSaved = true;
        System.out.println("Item deleted.");
    }

    private static void insertItem() {
        int index = SafeInput.getRangedInt(in, "Enter position to insert", 0, lines.size());
        String item = SafeInput.getNonZeroLenString(in, "Enter item to insert: ");
        lines.add(index, item);
        needsToBeSaved = true;
        System.out.println("Item inserted.");
    }

    private static void moveItem() {
        if (lines.isEmpty()) {
            System.out.println("Nothing to move.");
            return;
        }
        int fromIndex = SafeInput.getRangedInt(in, "Enter item number to move", 0, lines.size() - 1);
        int toIndex = SafeInput.getRangedInt(in, "Enter new position", 0, lines.size() - 1);
        String item = lines.remove(fromIndex);
        lines.add(toIndex, item);
        needsToBeSaved = true;
        System.out.println("Item moved.");
    }

    private static void viewList() {
        showList();
    }

    private static void clearList() {
        lines.clear();
        needsToBeSaved = true;
        System.out.println("List cleared.");
    }

    // ---------- File Operations ----------
    private static void openList() {
        if (needsToBeSaved) {
            boolean saveFirst = SafeInput.getYNConfirm(in, "Unsaved changes detected. Save before opening new file?");
            if (saveFirst) saveList();
        }
        String fileName = SafeInput.getNonZeroLenString(in, "Enter filename to open (without .txt): ") + ".txt";
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            lines.clear();
            String line;
            while ((line = reader.readLine()) != null) {
                lines.add(line);
            }
            currentFileName = fileName;
            needsToBeSaved = false;
            System.out.println("List loaded from " + fileName);
        } catch (IOException e) {
            System.out.println("Error opening file: " + e.getMessage());
        }
    }

    private static void saveList() {
        if (currentFileName == null) {
            currentFileName = SafeInput.getNonZeroLenString(in, "Enter filename to save (without .txt): ") + ".txt";
        }
        try (PrintWriter writer = new PrintWriter(new FileWriter(currentFileName))) {
            for (String line : lines) {
                writer.println(line);
            }
            needsToBeSaved = false;
            System.out.println("List saved to " + currentFileName);
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }

    private static void quitProgram() {
        if (needsToBeSaved) {
            boolean saveFirst = SafeInput.getYNConfirm(in, "Unsaved changes detected. Save before quitting?");
            if (saveFirst) saveList();
        }
        System.out.println("Goodbye!");
    }
}