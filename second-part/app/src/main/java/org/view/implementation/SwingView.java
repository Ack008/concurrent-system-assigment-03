package org.view.implementation;
import org.view.api.View;
import org.model.*;
import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.event.*;

public class SwingView extends JFrame implements View {
    private static final long serialVersionUID = 1L;
    private final JButton stopButton;
    private InventoryPanel inventoryPanel;

    public void notifyAddInventory(Inventory inventory) {
        SwingUtilities.invokeLater(() -> {
            getContentPane().removeAll();
            inventoryPanel = new InventoryPanel(inventory);
            add(inventoryPanel);
            add(stopButton, BorderLayout.SOUTH);
            revalidate();
            repaint();
        });
    }

    public void notifyAddPdf(PDF pdf, Inventory inventory) {
        SwingUtilities.invokeLater(() -> requireInventoryPanel().addPDF(pdf, inventory));
    }

    public void notifyAddSubInventory(Inventory subInventory, Inventory inventory) {
        SwingUtilities.invokeLater(
                () -> requireInventoryPanel().addSubInventory(subInventory, inventory));
    }

    public SwingView() {
        setTitle("Inventory Viewer");
        setSize(800, 600);
        stopButton = new JButton("Stop Processing");
        stopButton.addActionListener((e) -> {});
        add(stopButton, BorderLayout.SOUTH);
        addWindowListener(new WindowAdapter(){
            public void windowClosing(WindowEvent ev){
                System.exit(-1);
            }
        });
        setVisible(true);
    }

    private InventoryPanel requireInventoryPanel() {
        if (inventoryPanel == null) {
            throw new IllegalStateException("Inventory has not been displayed yet");
        }
        return inventoryPanel;
    }
}
