package org.view.implementation;
import org.view.api.View;
import org.model.*;
import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.event.*;
import org.controller.Monitor;
public class SwingView extends JFrame implements View {
    private static final long serialVersionUID = 1L;
    private final JButton stopButton;
    private InventoryPanel inventoryPanel;
    private final Monitor monitor;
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

    public SwingView(final Monitor monitor) {
        this.monitor = monitor;
        setTitle("Inventory Viewer");
        setSize(800, 600);
        stopButton = new JButton("Stop Processing");
        stopButton.addActionListener((e) -> {
            monitor.requestStop();
            stopButton.setEnabled(false);
        });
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
