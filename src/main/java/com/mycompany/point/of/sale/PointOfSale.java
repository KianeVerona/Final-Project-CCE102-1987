package com.mycompany.point.of.sale;

import javax.swing.JOptionPane;

public class PointOfSale {
    // KUNG GUSTO MO MAPASAR BASAHA NING MGA COMMENT NA AKONG GI BILIN NYA STUDIHI GAMITANG AI LINE BY LINE KUNG DI MASABTAN
    //INGNA ANG AI NGA I BY COMMENT LANG PARA MAS MASABTAN
    
    // SO KANI GUYS MAO NI ANG MENU AKOA LANG GI LAHI PARA MA DALI OG KITA OG BASA
    static String[] names = {"Bottled Water", "Instant Noodles", "Bread Loaf",
                             "Canned Sardines", "Coffee Sachet", "Eggs (tray)"};
    static double[] prices = {15.00, 18.00, 55.00, 28.50, 8.50, 210.00};
    
    // MAO NI ANG MAIN DIRIA MAG SUGOD ANG TANAN
    public static void main(String[] args) {
        int[] qty = new int[names.length];
        double total = 0;

        // ANG DIRIA KAY MAG CGE RA SYAG PAKITA SA MENU UNTIL MO PINTOT SYAG 0 OR CANCEL
        while (true) {
            int choice = readInt(total, null); // NAA RA SA BABA NANG readInt og total
            if (choice == 0) break;
            if (choice < 1 || choice > names.length) {
                error("Choose a number from 0 to " + names.length + ".");
                continue;
            }
            int q; //MAO DI DIRI ANG QUANTITY OG PRICE CALCULATOR
            do {
                q = readInt(total, names[choice - 1]);
                if (q < 0) error("Quantity must be a whole number.");
            } while (q < 0);
            qty[choice - 1] += q;
            total += prices[choice - 1] * q;
        }
        
        //MAO NI ANG MO GAWAS KUNG WALAY GI ENTER NGA ITEMS NA NI CHECKOUT
        if (total == 0) {
            JOptionPane.showMessageDialog(null, "No items selected.");
            return;
        }

        // DIRI MAG BAYAD
        double payment = 0;
        while (true) {
            String text = JOptionPane.showInputDialog("Total: " + money(total) + "\nEnter payment:");
            if (text == null) { //PAG DILI MO BAYAD LIKE MO EXIT OR CANCEL
                JOptionPane.showMessageDialog(null, "Order cancelled.");
                return;
            }
            try {
                payment = Double.parseDouble(text);
            } catch (NumberFormatException e) {
                error("Enter a valid amount.");
                continue;
            }
            // ANG Math.round KAY PARA LANG DAWATON NIYA BOTH DECIMAL OG WHOLE NUMBER
            //KAY POSSIBLE MAR ERROR OG DILI ING ANION
            if (Math.round(payment * 100) < Math.round(total * 100)) {
                error("Insufficient payment! Short by " + money(total - payment));
                continue;
            }
            break;
        }
        //IN SHORT payment MINUS total RANI
        double change = Math.round(payment * 100 - total * 100) / 100.0;

        // RECEIPT NI I AI RA PAG EXPLAIN KAY LISOD
        String receipt = "========= RECEIPT =========\n";
        for (int i = 0; i < names.length; i++) {
            if (qty[i] > 0) {
                receipt += names[i] + "  x" + qty[i] + "  @ " + money(prices[i])
                        + "  =  " + money(prices[i] * qty[i]) + "\n";
            }
        }
        receipt += "---------------------------\n"
                 + "Total:     " + money(total) + "\n"
                 + "Payment:  " + money(payment) + "\n"
                 + "Change:   " + money(change);
        JOptionPane.showMessageDialog(null, receipt, "Receipt", JOptionPane.PLAIN_MESSAGE);
    }

    // KANI PUD I AI RANI PAG DI GYUD MASABTAN
    // BALI MAO NI ANG GA TABANG PARA MAG BALIK BALIK OG GAWAS SA JOptionPane
    static int readInt(double total, String product) {
        String message;
        if (product == null) {
            message = "===== PRODUCT MENU =====\n";
            for (int i = 0; i < names.length; i++) {
                message += (i + 1) + ".  " + names[i] + " - " + money(prices[i]) + "\n";
            }
            message += "0.  Checkout\n\nCurrent total: " + money(total) + "\nEnter product number:";
        } else {
            message = "Quantity for " + product + ":";
        }
        String text = JOptionPane.showInputDialog(message);
        if (text == null) return 0;
        try {
            return Integer.parseInt(text.trim()); //CONVERTER SA TEXT TO NUMBER
        } catch (NumberFormatException e) {
            return -1; //PARA MO INVALID KUNG DILI WHOLE NUMBER LIKE 1.1
        }
    }

    static String money(double amount) {
        return "PHP " + String.format("%.2f", amount);
    }

    static void error(String message) {
        JOptionPane.showMessageDialog(null, message, "Error", JOptionPane.ERROR_MESSAGE);
    }
}