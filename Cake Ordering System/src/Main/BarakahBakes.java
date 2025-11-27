package Main;

import java.awt.*;
import javax.swing.*;
import java.util.ArrayList;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class BarakahBakes {

    // --- GLOBAL/CLASS VARIABLES ---
    // Make the Order object accessible to all parts of the GUI/Controller
    private static Order currentOrder = new Order(); 
    
    // Components needed for updating the GUI
    private static JTextArea cartTextArea;
    private static JLabel subtotalLabel;
    private static JLabel totalLabel;
    private static JTextField discountCodeField;


    // Helper method to create the list of cake data (The Model Data)
    private static ArrayList<CakePicture> initializeMenu() {
        ArrayList<CakePicture> cakes = new ArrayList<>();
        
        // Cake Name, Flavor, Price (in Taka), Image Path - Updated image paths and prices
        cakes.add(new CakePicture("Chocolate Truffle", "Chocolate", 1200.0, "images/Truffles.jpg"));
        cakes.add(new CakePicture("Roshmalai Cake", "Roshmolai", 1100.0, "images/roshmolai.jpg"));
        cakes.add(new CakePicture("Black Forest", "Cherry & Cream", 1050.0, "images/Blackforest.jpg"));
        cakes.add(new CakePicture("Vanilla Cake", "Vanilla", 800.0, "images/vanilla.jpg"));
        cakes.add(new CakePicture("Butterscotch Delight", "Butterscotch", 950.0, "images/Butterscotch.jpg"));
        cakes.add(new CakePicture("Caramel Crunch", "Caramel", 1300.0, "images/caramel.jpg"));
        cakes.add(new CakePicture("White Forest", "Cherry & WhiteChocolate", 1150.0, "images/white.jpg"));
        cakes.add(new CakePicture("Mini Tub Cakes", "Chocolate", 290.0, "images/tub cake.jpg"));
        cakes.add(new CakePicture("Brownie Box", "Chocolaty & Nutty", 350.0, "images/brownie.jpg"));
        
        return cakes;
    }

    // --- Helper function to refresh the order display ---
    private static void updateOrderSummary() {
        // 1. Update the list of items
        StringBuilder cartContent = new StringBuilder("ITEMS:\n");
        for (CakePicture cake : currentOrder.getItems()) {
            cartContent.append("- ").append(cake.getName()).append(" (৳").append(String.format("%.2f", cake.getPrice())).append(")\n");
        }
        cartTextArea.setText(cartContent.toString());

        // 2. Update the totals
        double subtotal = currentOrder.calculateSubtotal();
        double total = currentOrder.calculateTotal();
        
        subtotalLabel.setText("Subtotal: ৳" + String.format("%.2f", subtotal));

        // Display applied discount if applicable
        String discountText = "";
        if (currentOrder.getDiscountPercentage() > 0) {
             discountText = String.format(" (%.0f%% off)", currentOrder.getDiscountPercentage() * 100);
        }

        totalLabel.setText("FINAL TOTAL" + discountText + ": ৳" + String.format("%.2f", total));
    }


    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("🍰 Barakah Bakes");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(1200, 750); // Increased size to fit the side panel
            frame.setLayout(new BorderLayout());

            ArrayList<CakePicture> cakeList = initializeMenu();
            
         // Define a custom light color (e.g., a very light beige or yellow)
            Color bakeryBackground = new Color(255, 192, 203); // Hex: FFFaF0 (Floral White / very light beige)

            // --- 1. Menu Panel (Left/Center) ---
            
            JPanel menuWrapperPanel = new JPanel(new BorderLayout());
            // Set the background color for the main wrapper
            menuWrapperPanel.setBackground(bakeryBackground); 
            
            JLabel titleLabel = new JLabel("Our Premium Cakes and Prices", SwingConstants.CENTER);
            titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
            // Make sure the title label's background is also visible
            titleLabel.setOpaque(true);
            titleLabel.setBackground(new Color(255, 248, 220)); // Cornsilk (slightly richer color)
            menuWrapperPanel.add(titleLabel, BorderLayout.NORTH);

            JPanel contentPanel = new JPanel(new GridLayout(0, 3, 20, 20));
            // Set the background color for the grid panel
            contentPanel.setBackground(bakeryBackground); 
            contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

            // Loop through the data to create visual panels
            for (CakePicture cake : cakeList) {
                JPanel itemPanel = new JPanel();
                itemPanel.setLayout(new BorderLayout()); 
                itemPanel.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
                
                // --- Image Display (SAME AS UPDATE 2) ---
                JLabel imageLabel = new JLabel();
                try {
                    ImageIcon originalIcon = new ImageIcon(cake.getImagePath());
                    Image scaledImage = originalIcon.getImage().getScaledInstance(200, 150, Image.SCALE_SMOOTH); 
                    imageLabel.setIcon(new ImageIcon(scaledImage));
                    imageLabel.setHorizontalAlignment(SwingConstants.CENTER);
                } catch (Exception e) {
                    imageLabel.setText("Image Not Found");
                    imageLabel.setHorizontalAlignment(SwingConstants.CENTER);
                    imageLabel.setPreferredSize(new Dimension(200, 150));
                }
                
                // --- Text Details (PRICE FORMATTED WITH TAKA SYMBOL) ---
                String details = "<html><center><b>" + cake.getName() + "</b> (" + cake.getFlavor() + ")<br>" 
                               + "<span style='color: green; font-size: 14pt;'>৳" + String.format("%.2f", cake.getPrice()) + "</span></center></html>";
                               
                JLabel detailLabel = new JLabel(details, SwingConstants.CENTER);
                detailLabel.setBorder(BorderFactory.createEmptyBorder(5, 0, 10, 0));

                
                JButton addButton = new JButton("Add to Cart");
                
                addButton.addActionListener(new ActionListener() {
                    
                    public void actionPerformed(ActionEvent e) {
                        currentOrder.addItem(cake); // Add the specific cake object to the order
                        updateOrderSummary();      // Update the side panel display
                        JOptionPane.showMessageDialog(frame, cake.getName() + " added to cart!");
                    }
                });
                
                // Add components to the item panel
                itemPanel.add(imageLabel, BorderLayout.CENTER);
                itemPanel.add(detailLabel, BorderLayout.SOUTH);
                itemPanel.add(addButton, BorderLayout.NORTH); 
                
                contentPanel.add(itemPanel);
            }

            menuWrapperPanel.add(new JScrollPane(contentPanel), BorderLayout.CENTER); 
            frame.add(menuWrapperPanel, BorderLayout.CENTER);


            // --- 2. Order Summary Panel (Right Side - Update 3) ---
            JPanel orderPanel = new JPanel();
            orderPanel.setLayout(new BoxLayout(orderPanel, BoxLayout.Y_AXIS));
            orderPanel.setPreferredSize(new Dimension(300, 700)); // Fixed width for the order panel
            orderPanel.setBorder(BorderFactory.createTitledBorder("🛒 Order Summary"));
            
            // Text area to list items
            cartTextArea = new JTextArea(15, 25);
            cartTextArea.setEditable(false);
            cartTextArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
            JScrollPane cartScrollPane = new JScrollPane(cartTextArea);

            // Discount Input
            JPanel discountPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
            discountPanel.add(new JLabel("Offer Code:"));
            discountCodeField = new JTextField(10);
            JButton applyDiscountButton = new JButton("Apply");
            discountPanel.add(discountCodeField);
            discountPanel.add(applyDiscountButton);

            // Total Labels
            subtotalLabel = new JLabel("Subtotal: ৳0.00");
            totalLabel = new JLabel("FINAL TOTAL: ৳0.00");
            totalLabel.setFont(new Font("Arial", Font.BOLD, 16));

            // --- Apply Discount Logic ---
            applyDiscountButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    String code = discountCodeField.getText().trim();
                    if (code.equalsIgnoreCase("BARAKAH10")) {
                        currentOrder.setDiscountPercentage(0.10); // 10% off
                        JOptionPane.showMessageDialog(frame, "🎉 10% Discount Applied!", "Offer Accepted", JOptionPane.INFORMATION_MESSAGE);
                    } else if (code.equalsIgnoreCase("BARAKAH20")) {
                        currentOrder.setDiscountPercentage(0.20); // Example 20% off for buy-one-get-one
                        JOptionPane.showMessageDialog(frame, "🎉 BOGO Discount (20%) Applied!", "Offer Accepted", JOptionPane.INFORMATION_MESSAGE);
                    } 
                    else {
                        currentOrder.setDiscountPercentage(0.0);
                        JOptionPane.showMessageDialog(frame, "Invalid or Expired Code.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                    updateOrderSummary();
                }
            });

            // Final components added to the Order Panel
            orderPanel.add(cartScrollPane);
            orderPanel.add(Box.createVerticalStrut(10)); // Spacer
            orderPanel.add(discountPanel);
            orderPanel.add(Box.createVerticalStrut(10)); // Spacer
            orderPanel.add(subtotalLabel);
            orderPanel.add(totalLabel);

         // Final Checkout Button
            JButton checkoutButton = new JButton("Proceed to Checkout");
            orderPanel.add(Box.createVerticalStrut(20)); // Larger Spacer
            orderPanel.add(checkoutButton);

            // --- ADD CHECKOUT LOGIC HERE ---
            checkoutButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    double finalTotal = currentOrder.calculateTotal();
                    
                    if (finalTotal > 0 && currentOrder.getItems().size() > 0) {
                        // 1. Confirmation Message
                        String confirmationMessage = "Order Confirmed!\n"
                                + "-------------------------------\n"
                                + "Total Items: " + currentOrder.getItems().size() + "\n"
                                + "Final Amount Due: ৳" + String.format("%.2f", finalTotal) + "\n"
                                + "Thank you for shopping with Barakah Bakes!";
                        
                        // Display the confirmation message in a dialog box
                        JOptionPane.showMessageDialog(frame, confirmationMessage, 
                                "Order Successful! 🎉", JOptionPane.INFORMATION_MESSAGE);

                        // 2. Clear the Cart for the next customer
                        currentOrder.clearItems();
                        discountCodeField.setText("");
                        updateOrderSummary(); // Refresh the GUI to show empty cart
                        
                    } else if (currentOrder.getItems().size() == 0) {
                        // Error message if the cart is empty
                        JOptionPane.showMessageDialog(frame, "Your cart is empty. Please add some delicious cakes!", 
                                "Checkout Error", JOptionPane.WARNING_MESSAGE);
                    }
                }
            });
            
            
            // Add the Order Panel to the East (Right) side of the frame
            frame.add(orderPanel, BorderLayout.EAST);
            
            // Initial update for clean start
            updateOrderSummary(); 

            frame.setLocationRelativeTo(null); 
            frame.setVisible(true);
        });
    }
}