package org.view.api;
import org.model.*;
public interface View {
    /**
     * Notify the view that a new inventory has been added.
     * @param inventory
     */
    public void notifyAddInventory(Inventory inventory);
    /**
     * Notify the view that a PDF has been added to an inventory.
     * @param pdf
     * @param inventory
     */
    public void notifyAddPdf(PDF pdf, Inventory inventory);
    /**
     * Notify the view that a sub-inventory has been added to an inventory.
     * @param subInventory
     * @param inventory
     */
    public void notifyAddSubInventory(Inventory subInventory, Inventory inventory);
}
