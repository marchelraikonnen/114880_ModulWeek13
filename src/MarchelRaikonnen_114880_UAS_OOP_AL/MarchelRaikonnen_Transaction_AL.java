package MarchelRaikonnen_114880_UAS_OOP_AL;

import java.util.*;
import java.io.*;
import java.time.*;

public class MarchelRaikonnen_Transaction_AL {
    private List<String> transactionLog = new ArrayList<>();
    private double totalRevenue = 0.0;
    private Map<String, Integer> soldPerCategory = new HashMap<>();
    private final String reportFile = "Report.txt";
    private Random rand = new Random();

    public static class LineItem {
        public String itemId;
        public int quantity;
        public double lineTotal;
        public LineItem(String itemId, int quantity, double lineTotal) {
            this.itemId = itemId;
            this.quantity = quantity;
            this.lineTotal = lineTotal;
        }
    }

    public boolean processPurchase(MarchelRaikonnen_InventoryManager_AL inv, Map<String,Integer> cart) {
        try {
            for (Map.Entry<String,Integer> e : cart.entrySet()) {
                MarchelRaikonnen_Item_AL it = inv.getItem(e.getKey());
                if (it == null) throw new IllegalArgumentException("Item not found: " + e.getKey());
                if (it.getStock() < e.getValue()) throw new IllegalArgumentException("Insufficient stock for: " + it.getName());
            }
            List<LineItem> lines = new ArrayList<>();
            int totalItems = 0;
            for (Map.Entry<String,Integer> e : cart.entrySet()) {
                MarchelRaikonnen_Item_AL it = inv.getItem(e.getKey());
                int qty = e.getValue();
                double price = it.getPrice();
                totalItems += qty;
                double lineTotal = applyFlashSaleIfAny(it, qty, price);
                double discounted = it.applyDiscount(qty, price);
                if (discounted < lineTotal) lineTotal = discounted;
                boolean ok = it.reduceStock(qty);
                if (!ok) throw new IllegalStateException("Unexpected stock error");
                lines.add(new LineItem(it.getId(), qty, lineTotal));
                soldPerCategory.put(it.getCategory(), soldPerCategory.getOrDefault(it.getCategory(),0) + qty);
                totalRevenue += lineTotal;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("TIME=").append(LocalDateTime.now().toString()).append(";");
            for (LineItem li : lines) {
                sb.append(li.itemId).append("x").append(li.quantity).append("@").append(li.lineTotal).append(";");
            }
            transactionLog.add(sb.toString());
            saveReport();
            inv.saveToFile();
            return true;
        } catch (Exception e) {
            System.out.println("Transaction failed: " + e.getMessage());
            return false;
        }
    }

    private double applyFlashSaleIfAny(MarchelRaikonnen_Item_AL it, int qty, double price) {
        LocalDate d = LocalDate.now();
        if (d.getDayOfMonth() == d.getMonthValue()) {
            int pct = rand.nextInt(21) + 5;
            double total = qty * price * (1 - pct / 100.0);
            return total;
        }
        return qty * price;
    }

    void saveReport() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(reportFile))) {
            pw.println("TotalRevenue=" + totalRevenue);
            pw.println("SoldPerCategory:");
            for (Map.Entry<String,Integer> e : soldPerCategory.entrySet()) {
                pw.println(e.getKey() + ":" + e.getValue());
            }
            pw.println("Transactions:");
            for (String t : transactionLog) pw.println(t);
        } catch (Exception e) {
            System.out.println("Error writing report: " + e.getMessage());
        }
    }

    public double getTotalRevenue() { return totalRevenue; }
    public Map<String,Integer> getSoldPerCategory() { return soldPerCategory; }
    public List<String> getTransactionLog() { return transactionLog; }
}

