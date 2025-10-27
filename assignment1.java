import java.util.Scanner;
import java.lang.Math;

/**
 * The FloridianToothRecords program manages dental records for Florida families.
 * It records tooth information for family members and provides various operations
 * including printing records, extracting teeth, and calculating root canal indices.
 *
 * @author Your Name
 * @version 1.0
 */
public class assignment1 {

    private static final int MAX_FAMILY_SIZE = 6;
    private static final int MAX_TEETH_PER_ROW = 8;
    private static final Scanner scanner = new Scanner(System.in);

    /**
     * Main method that orchestrates the entire program flow.
     *
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        displayWelcomeMessage();

        // Phase 1: Data Collection
        int familySize = getValidNumberOfPeople();
        String[] names = new String[familySize];
        char[][][] teeth = new char[familySize][2][MAX_TEETH_PER_ROW];

        getFamilyData(names, teeth, familySize);

        // Phase 2: Menu Processing
        processMenuLoop(names, teeth, familySize);
    }

    /**
     * Displays the welcome message for the program.
     */
    private static void displayWelcomeMessage() {
        System.out.println("Welcome to the Floridian Tooth Records");
        System.out.println("--------------------------------------");
    }

    /**
     * Gets and validates the number of people in the family.
     *
     * @return valid number of family members (1-6)
     */
    private static int getValidNumberOfPeople() {
        int number;
        do {
            System.out.print("Please enter number of people in the family : ");
            number = scanner.nextInt();
            scanner.nextLine(); // consume newline

            if (number < 1 || number > MAX_FAMILY_SIZE) {
                System.out.print("Invalid number of people, try again         : ");
            }
        } while (number < 1 || number > MAX_FAMILY_SIZE);

        return number;
    }

    /**
     * Collects family member data including names and tooth information.
     *
     * @param names array to store family member names
     * @param teeth 3D array to store tooth information
     * @param familySize number of family members
     */
    private static void getFamilyData(String[] names, char[][][] teeth, int familySize) {
        for (int i = 0; i < familySize; i++) {
            System.out.print("Please enter the name for family member " + (i + 1) + "   : ");
            names[i] = scanner.nextLine();

            // Get uppers
            char[] uppers = getToothString("uppers", names[i]);
            teeth[i][0] = uppers;

            // Get lowers
            char[] lowers = getToothString("lowers", names[i]);
            teeth[i][1] = lowers;
        }
    }

    /**
     * Gets and validates a tooth string for a specific layer.
     *
     * @param layer "uppers" or "lowers"
     * @param name family member name for error messages
     * @return validated tooth character array
     */
    private static char[] getToothString(String layer, String name) {
        char[] teeth = new char[MAX_TEETH_PER_ROW];
        // Initialize with empty teeth
        for (int i = 0; i < MAX_TEETH_PER_ROW; i++) {
            teeth[i] = ' ';
        }

        boolean valid;
        do {
            valid = true;
            System.out.print("Please enter the " + layer + " for " + name + "       : ");
            String input = scanner.nextLine().toUpperCase();

            if (input.length() > MAX_TEETH_PER_ROW) {
                System.out.print("Too many teeth, try again                   : ");
                valid = false;
                continue;
            }

            // Validate each character
            for (int i = 0; i < input.length(); i++) {
                char c = input.charAt(i);
                if (c != 'I' && c != 'B' && c != 'M') {
                    System.out.print("Invalid teeth types, try again              : ");
                    valid = false;
                    break;
                }
                teeth[i] = c;
            }
        } while (!valid);

        return teeth;
    }

    /**
     * Main menu processing loop.
     *
     * @param names array of family member names
     * @param teeth 3D array of tooth data
     * @param familySize number of family members
     */
    private static void processMenuLoop(String[] names, char[][][] teeth, int familySize) {
        char choice;
        do {
            displayMenu();
            choice = getMenuChoice();

            switch (Character.toUpperCase(choice)) {
                case 'P':
                    printRecords(names, teeth, familySize);
                    break;
                case 'E':
                    extractTooth(names, teeth, familySize);
                    break;
                case 'R':
                    calculateRootCanal(teeth, familySize);
                    break;
                case 'X':
                    exitProgram();
                    break;
            }
        } while (Character.toUpperCase(choice) != 'X');
    }

    /**
     * Displays the main menu options.
     */
    private static void displayMenu() {
        System.out.print("\n(P)rint, (E)xtract, (R)oot, e(X)it          : ");
    }

    /**
     * Gets and validates menu choice.
     *
     * @return valid menu choice character
     */
    private static char getMenuChoice() {
        char choice;
        do {
            String input = scanner.nextLine();
            if (input.length() == 0) {
                choice = ' ';
                continue;
            }
            choice = input.charAt(0);

            char upperChoice = Character.toUpperCase(choice);
            if (upperChoice != 'P' && upperChoice != 'E' && upperChoice != 'R' && upperChoice != 'X') {
                System.out.print("Invalid menu option, try again              : ");
            } else {
                break;
            }
        } while (true);

        return choice;
    }

    /**
     * Prints all family dental records.
     *
     * @param names array of family member names
     * @param teeth 3D array of tooth data
     * @param familySize number of family members
     */
    private static void printRecords(String[] names, char[][][] teeth, int familySize) {
        for (int i = 0; i < familySize; i++) {
            System.out.println("\n" + names[i]);
            System.out.print("  Uppers: ");
            printToothRow(teeth[i][0]);
            System.out.print("  Lowers: ");
            printToothRow(teeth[i][1]);
        }
    }

    /**
     * Prints a single row of teeth with numbering.
     *
     * @param toothRow array of teeth for one row
     */
    private static void printToothRow(char[] toothRow) {
        for (int j = 0; j < MAX_TEETH_PER_ROW; j++) {
            if (toothRow[j] != ' ') {
                System.out.print(" " + (j + 1) + ":" + toothRow[j]);
            }
        }
        System.out.println();
    }

    /**
     * Extracts a specified tooth from a family member.
     *
     * @param names array of family member names
     * @param teeth 3D array of tooth data
     * @param familySize number of family members
     */
    private static void extractTooth(String[] names, char[][][] teeth, int familySize) {
        // Get family member
        int memberIndex = getFamilyMemberIndex(names, familySize);
        if (memberIndex == -1) return;

        // Get tooth layer
        int layerIndex = getToothLayerIndex();
        if (layerIndex == -1) return;

        // Get tooth number and extract
        extractSpecificTooth(teeth, memberIndex, layerIndex);
    }

    /**
     * Gets and validates family member name.
     *
     * @param names array of family member names
     * @param familySize number of family members
     * @return index of family member or -1 if invalid
     */
    private static int getFamilyMemberIndex(String[] names, int familySize) {
        int index;
        do {
            System.out.print("Which family member                         : ");
            String name = scanner.nextLine();

            index = -1;
            for (int i = 0; i < familySize; i++) {
                if (names[i].equalsIgnoreCase(name)) {
                    index = i;
                    break;
                }
            }

            if (index == -1) {
                System.out.print("Invalid family member, try again            : ");
            }
        } while (index == -1);

        return index;
    }

    /**
     * Gets and validates tooth layer (upper or lower).
     *
     * @return 0 for upper, 1 for lower, or -1 if invalid
     */
    private static int getToothLayerIndex() {
        char layer;
        do {
            System.out.print("Which tooth layer (U)pper or (L)ower        : ");
            String input = scanner.nextLine();
            if (input.length() == 0) {
                layer = ' ';
                continue;
            }
            layer = input.charAt(0);

            char upperLayer = Character.toUpperCase(layer);
            if (upperLayer == 'U') return 0;
            if (upperLayer == 'L') return 1;

            System.out.print("Invalid layer, try again                    : ");
        } while (true);
    }

    /**
     * Gets tooth number and performs extraction.
     *
     * @param teeth 3D array of tooth data
     * @param memberIndex index of family member
     * @param layerIndex index of tooth layer (0=upper, 1=lower)
     */
    private static void extractSpecificTooth(char[][][] teeth, int memberIndex, int layerIndex) {
        int toothNumber;
        do {
            System.out.print("Which tooth number                          : ");
            toothNumber = scanner.nextInt();
            scanner.nextLine(); // consume newline

            if (toothNumber < 1 || toothNumber > MAX_TEETH_PER_ROW) {
                System.out.print("Invalid tooth number, try again             : ");
            } else if (teeth[memberIndex][layerIndex][toothNumber - 1] == 'M') {
                System.out.print("Missing tooth, try again                    : ");
            } else if (teeth[memberIndex][layerIndex][toothNumber - 1] == ' ') {
                System.out.print("No tooth there, try again                   : ");
            } else {
                teeth[memberIndex][layerIndex][toothNumber - 1] = 'M';
                break;
            }
        } while (true);
    }

    /**
     * Calculates and displays root canal indices.
     *
     * @param teeth 3D array of tooth data
     * @param familySize number of family members
     */
    private static void calculateRootCanal(char[][][] teeth, int familySize) {
        int I = 0, B = 0, M = 0;

        // Count all teeth
        for (int i = 0; i < familySize; i++) {
            for (int j = 0; j < 2; j++) {
                for (int k = 0; k < MAX_TEETH_PER_ROW; k++) {
                    char tooth = teeth[i][j][k];
                    if (tooth == 'I') I++;
                    else if (tooth == 'B') B++;
                    else if (tooth == 'M') M++;
                }
            }
        }

        // Calculate roots: Ix² + Bx - M = 0
        double discriminant = B * B + 4.0 * I * M;

        if (discriminant < 0) {
            System.out.println("No real roots exist for the family's dental data.");
        } else {
            double root1 = (-B + Math.sqrt(discriminant)) / (2.0 * I);
            double root2 = (-B - Math.sqrt(discriminant)) / (2.0 * I);

            System.out.printf("One root canal at     %.2f\n", root1);
            System.out.printf("Another root canal at %.2f\n", root2);
        }
    }

    /**
     * Displays exit message and closes the program.
     */
    private static void exitProgram() {
        System.out.println("\nExiting the Floridian Tooth Records :-)");
        scanner.close();
    }
}