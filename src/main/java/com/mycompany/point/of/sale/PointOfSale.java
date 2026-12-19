package com.mycompany.point.of.sale;

import javax.swing.JOptionPane;
import java.util.Arrays;

public class PointOfSale {
    
    static String[] names = {"Bottled Water", "Instant Noodles", "Bread Loaf",
                             "Canned Sardines", "Coffee Sachet", "Eggs (tray)"};
    static double[] prices = {15.00, 18.00, 55.00, 28.50, 8.50, 210.00};
    
    public static void main(String[] args) {
        while (true) {
        int[] qty = new int[names.length];
        double total = 0;

        while (true) {
            int choice = readInt(total, null);
            if (choice == 0) break;
            if (choice < 1 || choice > names.length) {
                error("Choose a number from 0 to " + names.length + ".");
                continue;
            }
            int q;
            do {
                q = readInt(total, names[choice - 1]);
                if (q < 0) error("Quantity must be a whole number.");
            } while (q < 0);
            qty[choice - 1] += q;
            total += prices[choice - 1] * q;
        }
        
        if (total == 0) {
            JOptionPane.showMessageDialog(null, "No items selected.");
            return;
        }

        double payment = 0;
        while (true) {
            String text = JOptionPane.showInputDialog("Total: " + money(total) + "\nEnter payment:");
            if (text == null) {
                JOptionPane.showMessageDialog(null, "Order cancelled.");
                return;
            }
            try {
                payment = Double.parseDouble(text);
            } catch (NumberFormatException e) {
                error("Enter a valid amount.");
                continue;
            }
            
            if (Math.round(payment * 100) < Math.round(total * 100)) {
                error("Insufficient payment! Short by " + money(total - payment));
                continue;
            }
            break;
        }

        double change = Math.round(payment * 100 - total * 100) / 100.0;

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
        int again = JOptionPane.showConfirmDialog(
            null, 
            "Would u like to proceed to another transaction.",
            "new transaction",
            JOptionPane.YES_NO_OPTION
        );

            if (again != JOptionPane.YES_OPTION) {
                JOptionPane.showMessageDialog(null, "Thank you for using our POS system");
                break;
            } 
    }
    }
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
            return Integer.parseInt(text.trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    static String money(double amount) {
        return "PHP " + String.format("%.2f", amount);
    }

    static void error(String message) {
        JOptionPane.showMessageDialog(null, message, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
