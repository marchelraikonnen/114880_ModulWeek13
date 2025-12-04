package MarchelRaikonnen_114880_UAS_OOP_AL;

public class MarchelRaikonnen_Merchandise_AL extends MarchelRaikonnen_Item_AL {
    private String size;

    public MarchelRaikonnen_Merchandise_AL(String id, String name, double price, int stock, String category, String size) {
        super(id, name, price, stock, category);
        this.size = size;
    }

    public String getSize() { return size; }
    public void setSize(String size) { this.size = size; }

    @Override
    public double applyDiscount(int quantity, double price) {
        double total = super.applyDiscount(quantity, price);
        return total;
    }

    @Override
    public String print() {
        return super.print() + "|Merch|" + size;
    }
}
