public class PrjY1G1Storage {
    private String storageName;
    private double capacity;
    private double currentCapacity = 0.00;

    private PrjY1G1Item[] items; //items object

    private int totalItems;

    public PrjY1G1Storage(String name, double capacity) { //constructor
        this.storageName = name;
        this.capacity = capacity;
        this.currentCapacity = 0;
        this.totalItems = 0;
        this.items = new PrjY1G1Item[10]; //just setting default item array capacity
    }

    public void displayStorage() {
        System.out.println("============ STORAGE DETAILS =============");
        System.out.printf("%-25s: %s%n", "Name", storageName);
        System.out.printf("%-25s: %.2f cm³%n", "Total Capacity", capacity);
        System.out.printf("%-25s: %.2f cm³%n", "Used Space", currentCapacity);
        System.out.printf("%-25s: %.2f cm³%n", "Remaining Capacity", (capacity - currentCapacity));
        System.out.println("==========================================\n");
    }

    public String getStorageName() {
        return storageName;
    }

    public double getRemainingSpace() {
        return capacity - currentCapacity;
    }

    public double getCapacity() {
        return capacity;
    }

    public double getUsedSpace() {
        return currentCapacity;
    }

    public void expandItemArray() { //update array size with temp[]

        PrjY1G1Item[] temp = new PrjY1G1Item[items.length * 2]; //double array size
        for (int i = 0; i < items.length; i++) { //copy items[] into temp[]
            temp[i] = items[i];
        }

        items = temp; //items[] now has double the size
    }

    public boolean canAddItem(PrjY1G1Item item) { //does array have enough index? does storage box have enough capacity to fit item?
        return item.getCapacity() <= getRemainingSpace();
    }

    public int getItemCount() {
        return totalItems;
    }

    public boolean hasItems() {
        return totalItems > 0;
    }

    public boolean addItem(PrjY1G1Item item) {
        if (canAddItem(item)) {
            if (totalItems >= items.length) {
                expandItemArray();
            }

            items[totalItems] = item;
            totalItems++;
            currentCapacity += item.getCapacity();
            return true;
        }
        return false;
    }

    public void displayAllItems() {

        System.out.println("============== ITEM LIST =================");

        if (totalItems == 0) {
            System.out.println("No items found in this storage box.");
            System.out.println("==========================================\n");
            return;
        }

        System.out.printf("%-5s | %-20s | %12s%n", "No.", "Item Name", "Size (cm³)");
        System.out.println("------+----------------------+--------------");

        for (int i = 0; i < totalItems; i++) {
            PrjY1G1Item item = items[i];
            System.out.printf("%-5d | %-20s | %12.2f%n", (i + 1), item.getName(), item.getCapacity());
        }

        System.out.println("------------------------------------------");
        System.out.printf("Total Items: %d%n", totalItems);
        System.out.println("------------------------------------------\n");
    }
}