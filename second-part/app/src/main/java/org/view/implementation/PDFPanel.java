package org.view.implementation;

import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;

import org.model.PDF;

public class PDFPanel extends JPanel {
    private static final long serialVersionUID = 1L;
    public PDFPanel(PDF pdf) {
        // Implementation for displaying a single PDF in a panel
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        add(new JLabel("Name: " + pdf.name()));
        add(new JLabel("Path: " + pdf.path()));
        add(new JLabel("Number of Pages: " + pdf.numberOfPages()));
    }
}