package MarchelRaikonnen_114880_UAS_OOP_AL;

import java.util.*;
import java.io.*;

public class MarchelRaikonnen_InventoryManager_AL {
    private Map<String, MarchelRaikonnen_Item_AL> items = new LinkedHashMap<>();
    private final String itemsFile = "Items.txt";

    public MarchelRaikonnen_InventoryManager_AL() {
        loadFromFile();
    }

    public void addItem(MarchelRaikonnen_Item_AL item) {
        items.put(item.getId(), item);
        saveToFile();
    }

    public boolean editItem(String id, String name, double price, int stock, String category) {
        MarchelRaikonnen_Item_AL it = items.get(id);
        if (it == null) return false;
        it.setName(name);
        it.setPrice(price);
        it.setStock(stock);
        it.setCategory(category);
        saveToFile();
        return true;
    }

    public boolean deleteItem(String id) {
        if (items.remove(id) != null) {
            saveToFile();
            return true;
        }
        return false;
    }

    public List<MarchelRaikonnen_Item_AL> listAll() {
        return new ArrayList<>(items.values());
    }

    public List<MarchelRaikonnen_Item_AL> searchByName(String name) {
        List<MarchelRaikonnen_Item_AL> res = new ArrayList<>();
        for (MarchelRaikonnen_Item_AL it : items.values()) {
            if (it.getName().toLowerCase().contains(name.toLowerCase())) res.add(it);
        }
        return res;
    }

    public List<MarchelRaikonnen_Item_AL> searchByCategory(String category) {
        List<MarchelRaikonnen_Item_AL> res = new ArrayList<>();
        for (MarchelRaikonnen_Item_AL it : items.values()) {
            if (it.getCategory().equalsIgnoreCase(category)) res.add(it);
        }
        return res;
    }

    public MarchelRaikonnen_Item_AL getItem(String id) {
        return items.get(id);
    }

    void loadFromFile() {
        File f = new File(itemsFile);
        if (!f.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] p = line.split("\\|", -1);
                if (p.length < 5) continue;
                String id = p[0];
                String name = p[1];
                double price = Double.parseDouble(p[2]);
                int stock = Integer.parseInt(p[3]);
                String category = p[4];
                if (p.length >= 6) {
                    String type = p[5];
                    if (type.equalsIgnoreCase("Ticket")) {
                        String seat = p.length >= 7 ? p[6] : "";
                        items.put(id, new MarchelRaikonnen_Ticket_AL(id, name, price, stock, category, seat));
                    } else if (type.equalsIgnoreCase("Merch")) {
                        String size = p.length >= 7 ? p[6] : "";
                        items.put(id, new MarchelRaikonnen_Merchandise_AL(id, name, price, stock, category, size));
                    } else if (type.equalsIgnoreCase("Recording")) {
                        String format = p.length >= 7 ? p[6] : "";
                        items.put(id, new MarchelRaikonnen_Recording_AL(id, name, price, stock, category, format));
                    } else {
                        items.put(id, new MarchelRaikonnen_Merchandise_AL(id, name, price, stock, category, ""));
                    }
                } else {
                    items.put(id, new MarchelRaikonnen_Merchandise_AL(id, name, price, stock, category, ""));
                }
            }
        } catch (Exception e) {
            System.out.println("Error loading items: " + e.getMessage());
        }
    }

    void saveToFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(itemsFile))) {
            for (MarchelRaikonnen_Item_AL it : items.values()) {
                pw.println(it.print());
            }
        } catch (Exception e) {
            System.out.println("Error saving items: " + e.getMessage());
        }
    }
}


