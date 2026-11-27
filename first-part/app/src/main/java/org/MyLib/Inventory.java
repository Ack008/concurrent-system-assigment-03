package org.MyLib;
import java.util.List;
public class Inventory {
    private List<PDF> pdfList;
    private List<Inventory> subInventories;
    public Inventory(List<PDF> pdfList, List<Inventory> subInventories) {
        this.pdfList = pdfList;
        this.subInventories = subInventories;
    }
    public Inventory(){
        this(List.of(), List.of());
    }
    public List<PDF> getPdfList() {
        return pdfList;
    }
    public List<Inventory> getSubInventories() {
        return subInventories;
    }
    public void addPdf(PDF pdf) {
        pdfList.add(pdf);
    }
    public void addSubInventory(Inventory inventory) {
        subInventories.add(inventory);
    }
}