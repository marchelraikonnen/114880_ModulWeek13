package MarchelRaikonnen_114880_UAS_OOP_AL;

import java.util.*;
import java.io.*;

public class MarchelRaikonnen_Main_AL {
    private static Scanner sc = new Scanner(System.in);
    private static MarchelRaikonnen_InventoryManager_AL inv = new MarchelRaikonnen_InventoryManager_AL();
    private static MarchelRaikonnen_Transaction_AL tx = new MarchelRaikonnen_Transaction_AL();
    private static MarchelRaikonnen_ReportGenerator_AL rg = new MarchelRaikonnen_ReportGenerator_AL(tx);

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            showMenu();
            String choose = sc.nextLine().trim();
            switch (choose) {
                case "1": addItemMenu(); break;
                case "2": viewItems(); break;
                case "3": editItemMenu(); break;
                case "4": deleteItemMenu(); break;
                case "5": searchMenu(); break;
                case "6": purchaseMenu(); break;
                case "7": reportMenu(); break;
                case "0": running = false; break;
                default: System.out.println("Pilihan tidak valid");
            }
        }
        System.out.println("Keluar.");
    }

    private static void showMenu() {
        System.out.println("==== KASIR FESTIVAL ====");
        System.out.println("1. Tambah Barang");
        System.out.println("2. Lihat Semua Barang");
        System.out.println("3. Edit Barang");
        System.out.println("4. Hapus Barang");
        System.out.println("5. Cari Barang");
        System.out.println("6. Transaksi Pembelian");
        System.out.println("7. Laporan Penjualan");
        System.out.println("0. Keluar");
        System.out.print("Pilih: ");
    }

    private static void addItemMenu() {
        try {
            System.out.print("ID: "); String id = sc.nextLine().trim();
            if (id.isEmpty()) { System.out.println("ID tidak boleh kosong"); return; }
            if (inv.getItem(id) != null) { System.out.println("ID sudah ada"); return; }
            System.out.print("Nama: "); String name = sc.nextLine().trim();
            System.out.print("Harga: "); double price = Double.parseDouble(sc.nextLine().trim());
            System.out.print("Stok: "); int stock = Integer.parseInt(sc.nextLine().trim());
            System.out.println("Pilih tipe 1)Ticket 2)Merch 3)Recording");
            String tipe = sc.nextLine().trim();
            MarchelRaikonnen_Item_AL item;
            if (tipe.equals("1") || tipe.equalsIgnoreCase("Ticket")) {
                System.out.print("Seat info: "); String seat = sc.nextLine().trim();
                item = new MarchelRaikonnen_Ticket_AL(id, name, price, stock, "Ticket", seat);
            } else if (tipe.equals("2") || tipe.equalsIgnoreCase("Merch")) {
                System.out.print("Size: "); String size = sc.nextLine().trim();
                item = new MarchelRaikonnen_Merchandise_AL(id, name, price, stock, "Merch", size);
            } else {
                System.out.print("Format: "); String fmt = sc.nextLine().trim();
                item = new MarchelRaikonnen_Recording_AL(id, name, price, stock, "Recording", fmt);
            }
            inv.addItem(item);
            System.out.println("Barang ditambahkan.");
        } catch (Exception e) {
            System.out.println("Input invalid: " + e.getMessage());
        }
    }

    private static void viewItems() {
        List<MarchelRaikonnen_Item_AL> list = inv.listAll();
        if (list.isEmpty()) {
            System.out.println("Tidak ada barang.");
            return;
        }
        System.out.printf("%-10s %-20s %-12s %-6s %-12s %-20s%n", "ID", "Nama", "Harga", "Stok", "Kategori", "Extra");
        for (MarchelRaikonnen_Item_AL it : list) {
            String extra = "";
            if (it instanceof MarchelRaikonnen_Ticket_AL) extra = "Seat:" + ((MarchelRaikonnen_Ticket_AL) it).getSeatInfo();
            else if (it instanceof MarchelRaikonnen_Merchandise_AL) extra = "Size:" + ((MarchelRaikonnen_Merchandise_AL) it).getSize();
            else if (it instanceof MarchelRaikonnen_Recording_AL) extra = "Fmt:" + ((MarchelRaikonnen_Recording_AL) it).getFormat();
            System.out.printf("%-10s %-20s %-12.2f %-6d %-12s %-20s%n", it.getId(), it.getName(), it.getPrice(), it.getStock(), it.getCategory(), extra);
        }
    }

    private static void editItemMenu() {
        try {
            System.out.print("ID item yang diedit: "); String id = sc.nextLine().trim();
            MarchelRaikonnen_Item_AL it = inv.getItem(id);
            if (it == null) { System.out.println("Item tidak ditemukan"); return; }
            System.out.print("Nama baru: "); String name = sc.nextLine().trim();
            System.out.print("Harga baru: "); double price = Double.parseDouble(sc.nextLine().trim());
            System.out.print("Stok baru: "); int stock = Integer.parseInt(sc.nextLine().trim());
            System.out.print("Kategori baru (Ticket/Merch/Recording): "); String cat = sc.nextLine().trim();
            boolean ok = inv.editItem(id, name, price, stock, cat);
            System.out.println(ok ? "Terupdate." : "Gagal update.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void deleteItemMenu() {
        System.out.print("ID item yang dihapus: ");
        String id = sc.nextLine().trim();
        boolean ok = inv.deleteItem(id);
        System.out.println(ok ? "Terhapus." : "Gagal hapus / tidak ditemukan.");
    }

    private static void searchMenu() {
        System.out.println("1. Cari berdasarkan nama");
        System.out.println("2. Cari berdasarkan kategori");
        String c = sc.nextLine().trim();
        if (c.equals("1")) {
            System.out.print("Masukkan nama: ");
            String name = sc.nextLine().trim();
            List<MarchelRaikonnen_Item_AL> res = inv.searchByName(name);
            res.forEach(x -> System.out.println(x.print().replace("|", " | ")));
        } else if (c.equals("2")) {
            System.out.print("Masukkan kategori: ");
            String cat = sc.nextLine().trim();
            List<MarchelRaikonnen_Item_AL> res = inv.searchByCategory(cat);
            res.forEach(x -> System.out.println(x.print().replace("|", " | ")));
        } else {
            System.out.println("Pilihan tidak valid");
        }
    }

    private static void purchaseMenu() {
        Map<String,Integer> cart = new LinkedHashMap<>();
        while (true) {
            System.out.print("ID item dibeli (kosong untuk selesai): ");
            String id = sc.nextLine().trim();
            if (id.isEmpty()) break;
            System.out.print("Jumlah: ");
            int qty;
            try { qty = Integer.parseInt(sc.nextLine().trim()); } catch (Exception e) { System.out.println("Jumlah invalid"); continue; }
            cart.put(id, cart.getOrDefault(id,0) + qty);
        }
        if (cart.isEmpty()) { System.out.println("Keranjang kosong."); return; }
        boolean ok = tx.processPurchase(inv, cart);
        System.out.println(ok ? "Transaksi berhasil." : "Transaksi gagal.");
    }

    private static void reportMenu() {
        System.out.println(rg.generateSummary());
    }
}
