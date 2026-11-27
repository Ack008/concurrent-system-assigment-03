package org.MyLib;
import java.util.ArrayList;
import java.util.List;
public class Inventory {
    private List<PDF> pdfList;
    private List<Inventory> subInventories;
    public Inventory(List<PDF> pdfList, List<Inventory> subInventories) {
        this.pdfList = pdfList;
        this.subInventories = subInventories;
    }
    public Inventory(){
        this(new ArrayList<>(), new ArrayList<>());
    }
    public synchronized List<PDF> getPdfList() {
        return pdfList;
    }
    public synchronized List<Inventory> getSubInventories() {
        return subInventories;
    }
    public synchronized void addPdf(PDF pdf) {
        pdfList.add(pdf);
    }
    public synchronized void addSubInventory(Inventory inventory) {
        subInventories.add(inventory);
    }
    @Override
    public synchronized String toString() {
        StringBuilder result = new StringBuilder();
        appendTo(result, 0, "Inventory");
        return result.toString();
    }

    private void appendTo(StringBuilder result, int depth, String title) {
        String indent = "  ".repeat(depth);
        result.append(indent).append(title);

        if (pdfList.isEmpty() && subInventories.isEmpty()) {
            result.append(" (vuoto)");
            return;
        }

        for (PDF pdf : pdfList) {
            result.append(System.lineSeparator())
                    .append(indent).append("  - ").append(pdf).append("\n");
        }

        for (int i = 0; i < subInventories.size(); i++) {
            result.append(System.lineSeparator()).append("\n\n");
            subInventories.get(i).appendTo(
                    result,
                    depth + 1,
                    "Sotto-inventario " + (i + 1));
        }
    }
}