/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.inventorygui;

import javax.swing.SwingUtilities;

/**
 * Main class to launch the Inventory Management System application
 */
public class InventoryGUI {
    public static void main(String[] args) {
       
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                InventoryManagementSystem app = new InventoryManagementSystem();
                app.setVisible(true);
            }
        });
    }
}