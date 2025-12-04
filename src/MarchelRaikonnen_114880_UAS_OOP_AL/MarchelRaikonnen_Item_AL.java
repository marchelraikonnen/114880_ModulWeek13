package MarchelRaikonnen_114880_UAS_OOP_AL;

public abstract class MarchelRaikonnen_Item_AL implements MarchelRaikonnen_Printable_AL, MarchelRaikonnen_Discountable_AL {
    protected String id;
    protected String name;
    protected double price;
    protected int stock;
    protected String category;

    public MarchelRaikonnen_Item_AL(String id, String name, double price, int stock, String category) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.category = category;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getStock() { return stock; }
    public String getCategory() { return category; }

    public void setName(String name) { this.name = name; }
    public void setPrice(double price) { this.price = price; }
    public void setStock(int stock) { this.stock = stock; }
    public void setCategory(String category) { this.category = category; }

    public boolean reduceStock(int qty) {
        if (qty <= stock) {
            stock -= qty;
            return true;
        }
        return false;
    }

    @Override
    public double applyDiscount(int quantity, double price) {
        double total = quantity * price;
        if (quantity > 3) {
            total *= 0.90;
        }
        return total;
    }

    @Override
    public String print() {
        return id + "|" + name + "|" + price + "|" + stock + "|" + category;
    }
}
