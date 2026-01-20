/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.inventorygui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.LocalDateTime;
import java.util.List;

/**
 * The main GUI class for the Inventory Management System
 */
public class InventoryManagementSystem extends JFrame {
    // GUI Components
    private JPanel mainPanel;
    private JTextField txtProductId;
    private JTextField txtName;
    private JTextField txtQuantity;
    private JTextField txtPrice;
    private JTextField txtCreatedAt;
    private JTextField txtUpdatedAt;
    
    private JButton btnAdd;
    private JButton btnUpdate;
    private JButton btnDelete;
    private JButton btnClear;
    
    private JTable productTable;
    private DefaultTableModel tableModel;
    
    // Business logic
    private ProductManager productManager;
    
    /**
     * Constructor sets up the GUI and initializes the ProductManager
     */
    public InventoryManagementSystem() {
        // Initialize the product manager
        productManager = new ProductManager();
        
        // Set up the JFrame
        setTitle("Inventory Management System");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Initialize the main panel
        mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Create the form panel
        JPanel formPanel = createFormPanel();
        mainPanel.add(formPanel, BorderLayout.NORTH);
        
        // Create the table panel
        JPanel tablePanel = createTablePanel();
        mainPanel.add(tablePanel, BorderLayout.CENTER);
        
        // Add the main panel to the frame
        add(mainPanel);
        
        // Initialize the event handlers
        initializeEventHandlers();
    }
    
    /**
     * Creates the form panel with input fields and buttons
     * @return the form panel
     */
    private JPanel createFormPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Product Details"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);
        
        // Product ID
        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(new JLabel("Product ID:"), gbc);
        
        gbc.gridx = 1;
        gbc.gridy = 0;
        txtProductId = new JTextField(20);
        panel.add(txtProductId, gbc);
        
        // Name
        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(new JLabel("Name:"), gbc);
        
        gbc.gridx = 1;
        gbc.gridy = 1;
        txtName = new JTextField(20);
        panel.add(txtName, gbc);
        
        // Quantity
        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(new JLabel("Quantity:"), gbc);
        
        gbc.gridx = 1;
        gbc.gridy = 2;
        txtQuantity = new JTextField(20);
        panel.add(txtQuantity, gbc);
        
        // Price
        gbc.gridx = 0;
        gbc.gridy = 3;
        panel.add(new JLabel("Price:"), gbc);
        
        gbc.gridx = 1;
        gbc.gridy = 3;
        txtPrice = new JTextField(20);
        panel.add(txtPrice, gbc);
        
        // Created At
        gbc.gridx = 0;
        gbc.gridy = 4;
        panel.add(new JLabel("Created At:"), gbc);
        
        gbc.gridx = 1;
        gbc.gridy = 4;
        txtCreatedAt = new JTextField(20);
        txtCreatedAt.setEditable(false);
        panel.add(txtCreatedAt, gbc);
        
        // Updated At
        gbc.gridx = 0;
        gbc.gridy = 5;
        panel.add(new JLabel("Updated At:"), gbc);
        
        gbc.gridx = 1;
        gbc.gridy = 5;
        txtUpdatedAt = new JTextField(20);
        txtUpdatedAt.setEditable(false);
        panel.add(txtUpdatedAt, gbc);
        
        // Buttons panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        
        btnAdd = new JButton("Add");
        buttonPanel.add(btnAdd);
        
        btnUpdate = new JButton("Update");
        buttonPanel.add(btnUpdate);
        
        btnDelete = new JButton("Delete");
        buttonPanel.add(btnDelete);
        
        btnClear = new JButton("Clear");
        buttonPanel.add(btnClear);
        
        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridwidth = 2;
        panel.add(buttonPanel, gbc);
        
        return panel;
    }
    
    /**
     * Creates the table panel with a scrollable JTable
     * @return the table panel
     */
    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Product List"));
        
        // Create the table model with column names
        String[] columnNames = {"Product ID", "Name", "Quantity", "Price", "Created At", "Updated At"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Make the table non-editable
            }
        };
        
        // Create the table and add it to a scroll pane
        productTable = new JTable(tableModel);
        productTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(productTable);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    /**
     * Initializes all event handlers for the buttons and table
     */
    private void initializeEventHandlers() {
        // Add button handler
        btnAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addProduct();
            }
        });
        
        // Update button handler
        btnUpdate.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateProduct();
            }
        });
        
        // Delete button handler
        btnDelete.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteProduct();
            }
        });
        
        // Clear button handler
        btnClear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearForm();
            }
        });
        
        // Table click handler to fill the form with selected product
        productTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int selectedRow = productTable.getSelectedRow();
                if (selectedRow >= 0) {
                    String productId = (String) tableModel.getValueAt(selectedRow, 0);
                    fillFormWithProduct(productId);
                }
            }
        });
    }
    
    /**
     * Adds a new product based on the form data
     */
    private void addProduct() {
        // Validate the input fields
        if (!validateInputFields()) {
            return;
        }
        
        String productId = txtProductId.getText().trim();
        
        // Check if product ID already exists
        if (productManager.productExists(productId)) {
            JOptionPane.showMessageDialog(this, 
                "A product with this ID already exists.", 
                "Duplicate ID", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try {
            // Create a new product from the form data
            Product product = createProductFromForm();
            
            // Add the product using the ProductManager
            boolean success = productManager.addProduct(product);
            
            if (success) {
                JOptionPane.showMessageDialog(this, 
                    "Product added successfully.", 
                    "Success", 
                    JOptionPane.INFORMATION_MESSAGE);
                refreshTable();
                clearForm();
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Failed to add product.", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, 
                "Invalid number format for Quantity or Price.", 
                "Input Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * Updates an existing product based on the form data
     */
    private void updateProduct() {
        // Validate the input fields
        if (!validateInputFields()) {
            return;
        }
        
        String productId = txtProductId.getText().trim();
        
        // Check if product exists
        if (!productManager.productExists(productId)) {
            JOptionPane.showMessageDialog(this, 
                "Product with ID " + productId + " does not exist.", 
                "Not Found", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try {
            // Create a product with the updated data
            Product updatedProduct = createProductFromForm();
            
            // Update the product using the ProductManager
            boolean success = productManager.updateProduct(productId, updatedProduct);
            
            if (success) {
                JOptionPane.showMessageDialog(this, 
                    "Product updated successfully.", 
                    "Success", 
                    JOptionPane.INFORMATION_MESSAGE);
                refreshTable();
                fillFormWithProduct(productId); // Refresh the form with updated data
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Failed to update product.", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, 
                "Invalid number format for Quantity or Price.", 
                "Input Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * Deletes a product based on the product ID in the form
     */
    private void deleteProduct() {
        String productId = txtProductId.getText().trim();
        
        // Validate Product ID
        if (productId.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Please enter a Product ID to delete.", 
                "Input Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Check if product exists
        if (!productManager.productExists(productId)) {
            JOptionPane.showMessageDialog(this, 
                "Product with ID " + productId + " does not exist.", 
                "Not Found", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Confirm deletion
        int result = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to delete product with ID " + productId + "?", 
            "Confirm Deletion", 
            JOptionPane.YES_NO_OPTION);
        
        if (result == JOptionPane.YES_OPTION) {
            boolean success = productManager.deleteProduct(productId);
            
            if (success) {
                JOptionPane.showMessageDialog(this, 
                    "Product deleted successfully.", 
                    "Success", 
                    JOptionPane.INFORMATION_MESSAGE);
                refreshTable();
                clearForm();
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Failed to delete product.", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    /**
     * Fills the form with data from a product
     * @param productId the ID of the product to display
     */
    private void fillFormWithProduct(String productId) {
        Product product = productManager.getProductById(productId);
        
        if (product != null) {
            txtProductId.setText(product.getProductId());
            txtName.setText(product.getName());
            txtQuantity.setText(String.valueOf(product.getQuantity()));
            txtPrice.setText(String.valueOf(product.getPrice()));
            txtCreatedAt.setText(product.getFormattedCreatedAt());
            txtUpdatedAt.setText(product.getFormattedUpdatedAt());
            
            // Disable the Product ID field during update
            txtProductId.setEditable(false);
        }
    }
    
    /**
     * Clears all form fields and resets editability
     */
    private void clearForm() {
        txtProductId.setText("");
        txtName.setText("");
        txtQuantity.setText("");
        txtPrice.setText("");
        txtCreatedAt.setText("");
        txtUpdatedAt.setText("");
        
        // Make Product ID editable again
        txtProductId.setEditable(true);
    }
    
    /**
     * Refreshes the table with current product data
     */
    private void refreshTable() {
        // Clear the table
        tableModel.setRowCount(0);
        
        // Get all products from the ProductManager
        List<Product> products = productManager.viewProducts();
        
        // Add each product to the table
        for (Product product : products) {
            Object[] row = {
                product.getProductId(),
                product.getName(),
                product.getQuantity(),
                product.getPrice(),
                product.getFormattedCreatedAt(),
                product.getFormattedUpdatedAt()
            };
            tableModel.addRow(row);
        }
    }
    
    /**
     * Creates a Product object from the form data
     * @return a new Product with data from the form
     * @throws NumberFormatException if quantity or price are not valid numbers
     */
    private Product createProductFromForm() throws NumberFormatException {
        String productId = txtProductId.getText().trim();
        String name = txtName.getText().trim();
        int quantity = Integer.parseInt(txtQuantity.getText().trim());
        double price = Double.parseDouble(txtPrice.getText().trim());
        
        Product product = new Product(productId, name, quantity, price);
        
        // If this is an update and we have created/updated timestamps, preserve them
        if (!txtCreatedAt.getText().isEmpty()) {
            // We're simplifying here - in a real app, you'd parse the displayed date
            product.setCreatedAt(LocalDateTime.now());
        }
        
        return product;
    }
    
    /**
     * Validates all input fields
     * @return true if all fields are valid, false otherwise
     */
    private boolean validateInputFields() {
        // Check for empty fields
        if (txtProductId.getText().trim().isEmpty() ||
            txtName.getText().trim().isEmpty() ||
            txtQuantity.getText().trim().isEmpty() ||
            txtPrice.getText().trim().isEmpty()) {
            
            JOptionPane.showMessageDialog(this, 
                "All fields are required.", 
                "Input Error", 
                JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        // Validate quantity as an integer
        try {
            int quantity = Integer.parseInt(txtQuantity.getText().trim());
            if (quantity < 0) {
                JOptionPane.showMessageDialog(this, 
                    "Quantity must be a non-negative integer.", 
                    "Input Error", 
                    JOptionPane.ERROR_MESSAGE);
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, 
                "Quantity must be a valid integer.", 
                "Input Error", 
                JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        // Validate price as a double
        try {
            double price = Double.parseDouble(txtPrice.getText().trim());
            if (price < 0) {
                JOptionPane.showMessageDialog(this, 
                    "Price must be a non-negative number.", 
                    "Input Error", 
                    JOptionPane.ERROR_MESSAGE);
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, 
                "Price must be a valid number.", 
                "Input Error", 
                JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        return true;
    }
    
    /**
     * Main method to start the application
     * @param args command line arguments
     */
    public static void main(String[] args) {
        // Use the Event Dispatch Thread for Swing applications
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                InventoryManagementSystem app = new InventoryManagementSystem();
                app.setVisible(true);
            }
        });
    }
}