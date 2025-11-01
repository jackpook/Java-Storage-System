import java.util.Scanner;

public class PrjY1G1Main {
    private static final int CABINETCAP = 1000000; //constant of max cabinet cap
    private static PrjY1G1Storage[] storageBox = new PrjY1G1Storage[1000];
    private static int storageBoxCount = 0;
    private static double usedSpace = 0;
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        int option = 0;
        boolean running = true;

        System.out.println("\n==========================================");
        System.out.println("      WELCOME TO THE STORAGE SYSTEM");
        System.out.println("==========================================");
        System.out.println("Total cabinet capacity: " + CABINETCAP + " cm3");
        System.out.println("==========================================");

        while (running) {
            displayMenu();

            System.out.print("\nPlease enter a number to continue: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter 1-4.");
                scanner.nextLine(); // clear invalid input
                continue;
            }

            option = scanner.nextInt();
            scanner.nextLine();
            
            switch (option) {
                case 1:
                    createStorageBox();
                    break;
                case 2:
                    addItemToBox();
                    break;
                case 3:
                    viewItemFromBox();
                    break;
                case 4:
                    running = false;
                    System.out.println("\nClosing. Thanks for using The Storage System.");
                    break;
                default:
                    System.out.println("Invalid option. Please enter 1-4.");
            }
        }
    }

    public static void displayMenu() {
        System.out.println("\n==================== MENU ====================");
        System.out.println("1. Create new storage");
        System.out.println("2. Add new item");
        System.out.println("3. View items");
        System.out.println("4. Exit");
        System.out.print("\n==============================================");
    }

    public static void displayBoxes() {
        if (storageBoxCount == 0) {
            System.out.println("No storage boxes exist at the moment. Please create one first.");
            return;
        }

        System.out.println("\n=============== SELECT BOX ===================");
        for (int i = 0; i < storageBoxCount; i++) {
            System.out.printf("%-3d %-20s Space left: %.2f / %.2f cm3%n",
                    (i + 1),
                    storageBox[i].getStorageName(),
                    storageBox[i].getRemainingSpace(),
                    storageBox[i].getCapacity());
        }
        System.out.println("==============================================");
    }

    private static void createStorageBox() {
        System.out.println("\n========== CREATE STORAGE BOX ================");
        System.out.print("Enter new storage name: ");
        String storageName = scanner.nextLine().trim(); //trim removes any whitespace during input

        for (int i = 0; i < storageBoxCount; i++) { //duplicate storage name validation
            if (storageBox[i].getStorageName().equalsIgnoreCase(storageName)) {
                System.out.println("Storage box " + storageName + " already exists.");
                return;
            }
        }

        if (storageName.isEmpty()) { //storage name validation
            System.out.println("Storage name cannot be empty!");
            return;
        }

        System.out.print("Allocate storage box capacity (cm3): ");

        if (!scanner.hasNextDouble()) {
            System.out.println("Invalid input. Capacity must be a number.");
            scanner.nextLine();
            return;
        }

        double capacity = scanner.nextDouble();
        scanner.nextLine();

        if (capacity <= 0) { //storage capacity validation
            System.out.println("Capacity cannot be 0 or negative!");
            return;
        }

        if ((capacity + usedSpace) > CABINETCAP) { //checks if entered cap will exceed cabinet cap
            System.out.println("\nAdding this storage box will exceed cabinet capacity.");
            System.out.printf("Available cabinet space: %.2f cm3%n", (CABINETCAP - usedSpace));
            return;
        }

        storageBox[storageBoxCount] = new PrjY1G1Storage(storageName, capacity); //create new storage box at array index 0 with its name and capacity
        storageBoxCount++; //update box count for array index
        usedSpace += capacity; //update used space from cabinet capacity

        System.out.println("\nStorage box '" + storageName + "' successfully added.");
        System.out.printf("Remaining cabinet space: %.2f cm3%n", (CABINETCAP - usedSpace));
    }

    private static void addItemToBox() {
        String itemName = "";
        if (storageBoxCount == 0) { //check for available boxes
            System.out.println("No storage boxes exist at the moment. Please create one first.");
            return;
        }

        viewAvailableBoxes();

        System.out.print("\nWhich box No. would you like to add item to?: ");

        if (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Returning to main menu...");
            scanner.nextLine();
            return;
        }

        int boxIndex = scanner.nextInt();
        scanner.nextLine();

        if (boxIndex < 1 || boxIndex > storageBoxCount) {
            System.out.println("Invalid storage box number, please try again!");
            return;
        }

        PrjY1G1Storage chosenBox = storageBox[boxIndex - 1]; //load box info into chosenBox based on user given index

        System.out.println("\n=============== ADD ITEM =====================");
        System.out.print("Enter item name: ");
        itemName = scanner.nextLine().trim(); //get item name from user

        if (itemName.isEmpty()) { //check if item name entered is empty or not
            System.out.println("Item name cannot be empty!");
            return;
        }

        System.out.print("Enter item size for " + itemName + " (cm3): "); //get item size

        if (!scanner.hasNextDouble()) {
            System.out.println("Invalid input. Item size must be a number.");
            scanner.nextLine();
            return;
        }

        double itemSize = scanner.nextDouble();
        scanner.nextLine();

        if (itemSize <= 0) { //check if item size is valid
            System.out.println("Item size cannot be 0 or negative!");
            return;
        }

        PrjY1G1Item newItem = new PrjY1G1Item(itemName, itemSize); //create new item with given name and size
        boolean success = chosenBox.addItem(newItem);

        if (success) { //check storage box has enough capacity to fit item
            System.out.println("\nItem '" + itemName + "' successfully added to " + chosenBox.getStorageName() + ".");
            System.out.printf("Remaining capacity in %s: %.2f cm3%n", chosenBox.getStorageName(), chosenBox.getRemainingSpace());
        } else {
            System.out.println("\nUnable to add '" + itemName + "' into " + chosenBox.getStorageName() + " due to insufficient space.");
            System.out.printf("Remaining space: %.2f cm3%n", chosenBox.getRemainingSpace());
            System.out.printf("Item size: %.2f cm3%n", itemSize);
        }
    }

    private static void viewAvailableBoxes() {
        System.out.println("\n================ AVAILABLE BOXES =====================");
        System.out.printf("%-5s | %-15s | %12s | %12s%n", "No.", "Name", "Capacity", "Space left");
        System.out.println("------+-----------------+--------------+--------------");

        for (int i = 0; i < storageBoxCount; i++) { //show details of each box
            PrjY1G1Storage box = storageBox[i]; //go through each box and display details
            System.out.printf("%-5d | %-15s | %12.2f | %12.2f%n", (i + 1), box.getStorageName(), box.getCapacity(), box.getRemainingSpace());
        }
        System.out.println("------+-----------------+--------------+--------------");
    }

    private static void viewItemFromBox() {
        if (storageBoxCount == 0) {
            System.out.println("No storage boxes exist at the moment. Please create one first.");
            return;
        }

        viewAvailableBoxes();

        System.out.print("\nPlease enter box No. you wish to view: ");

        if (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Returning to main menu...");
            scanner.nextLine(); // clear invalid input
            return; // back to main menu
        }

        int boxNo = scanner.nextInt();
        scanner.nextLine();

        if (boxNo < 1 || boxNo > storageBoxCount) {
            System.out.println("Invalid number entered. Please try again.");
            return;
        }

        PrjY1G1Storage selectedBox = storageBox[boxNo - 1];

        System.out.println("\n=============== BOX INFORMATION =================");
        System.out.printf("%-15s: %32s%n", "Box name", selectedBox.getStorageName());
        System.out.printf("%-15s: %28.2f cm3%n", "Capacity", selectedBox.getCapacity());
        System.out.printf("%-15s: %28.2f cm3%n", "Used space", selectedBox.getUsedSpace());
        System.out.printf("%-15s: %28.2f cm3%n", "Space left", selectedBox.getRemainingSpace());
        System.out.println("=================================================");

        selectedBox.displayAllItems();
    }
}