package MarchelRaikonnen_114880_UAS_OOP_AL;

public class MarchelRaikonnen_Ticket_AL extends MarchelRaikonnen_Item_AL {
    private String seatInfo;

    public MarchelRaikonnen_Ticket_AL(String id, String name, double price, int stock, String category, String seatInfo) {
        super(id, name, price, stock, category);
        this.seatInfo = seatInfo;
    }

    public String getSeatInfo() { return seatInfo; }
    public void setSeatInfo(String seatInfo) { this.seatInfo = seatInfo; }

    @Override
    public double applyDiscount(int quantity, double price) {
        double total = super.applyDiscount(quantity, price);
        return total;
    }

    @Override
    public String print() {
        return super.print() + "|Ticket|" + seatInfo;
    }
}

