public class PrjY1G1Item{
    private String name="";
    private double capacity=0.00;
    public int length;

    public PrjY1G1Item(String name, double capacity){ //get name and capacity
        this.name=name;
        this.capacity=capacity;
    }

    public double getCapacity(){ //get capacity...... idk how else to describe this one
        return capacity;
    }

    public String getName(){
        return name;
    }

    public String toString(){
        return String.format("%-15s %.2f cm3", name, capacity); //padding, 2 decimals
    }
}