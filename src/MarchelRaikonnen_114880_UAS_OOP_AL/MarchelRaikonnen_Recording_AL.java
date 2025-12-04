package MarchelRaikonnen_114880_UAS_OOP_AL;

public class MarchelRaikonnen_Recording_AL extends MarchelRaikonnen_Item_AL {
    private String format;

    public MarchelRaikonnen_Recording_AL(String id, String name, double price, int stock, String category, String format) {
        super(id, name, price, stock, category);
        this.format = format;
    }

    public String getFormat() { return format; }
    public void setFormat(String format) { this.format = format; }

    @Override
    public double applyDiscount(int quantity, double price) {
        double total = super.applyDiscount(quantity, price);
        return total;
    }

    @Override
    public String print() {
        return super.print() + "|Recording|" + format;
    }
}

