package org.view.implementation;

import org.model.*;

import java.awt.BorderLayout;
import java.util.IdentityHashMap;
import java.util.Map;

import javax.swing.*;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;

public class InventoryPanel extends JPanel {
    private static final long serialVersionUID = 1L;
    private final Map<Inventory, DefaultMutableTreeNode> inventoryNodes = new IdentityHashMap<>();
    private final DefaultTreeModel treeModel;

    public InventoryPanel(Inventory inventory) {
        setLayout(new BorderLayout());
        DefaultMutableTreeNode root = createInventoryNode(inventory, "Inventory");
        treeModel = new DefaultTreeModel(root);
        add(new JScrollPane(new JTree(treeModel)), BorderLayout.CENTER);
    }

    public void addPDF(PDF pdf, Inventory inventory) {
        DefaultMutableTreeNode inventoryNode = requireInventoryNode(inventory);
        DefaultMutableTreeNode pdfTreeNode = new DefaultMutableTreeNode(pdf.toString());
        treeModel.insertNodeInto(
                pdfTreeNode,
                inventoryNode,
                inventoryNode.getChildCount());
    }

    public void addSubInventory(Inventory subInventory, Inventory parentInventory) {
        DefaultMutableTreeNode parentNode = requireInventoryNode(parentInventory);
        long subInventoryCount = inventoryNodes.values().stream()
                .filter(node -> node.getParent() == parentNode)
                .count();
        DefaultMutableTreeNode subInventoryNode = createInventoryNode(
                subInventory,
                "Sub-inventory " + (subInventoryCount + 1));
        treeModel.insertNodeInto(subInventoryNode, parentNode, parentNode.getChildCount());
    }

    private DefaultMutableTreeNode createInventoryNode(Inventory inventory, String label) {
        DefaultMutableTreeNode node = new DefaultMutableTreeNode(label);
        inventoryNodes.put(inventory, node);
        return node;
    }

    private DefaultMutableTreeNode requireInventoryNode(Inventory inventory) {
        DefaultMutableTreeNode node = inventoryNodes.get(inventory);
        if (node == null) {
            throw new IllegalArgumentException("Inventory is not part of this tree");
        }
        return node;
    }
}