package org.MyLib;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
public class Inventory {
    private final List<PDF> pdfList;
    private final List<Inventory> subInventories;
    private final ReentrantLock lock;

    public Inventory(List<PDF> pdfList, List<Inventory> subInventories) {
        this.pdfList = new ArrayList<>(pdfList);
        this.subInventories = new ArrayList<>(subInventories);
        this.lock = new ReentrantLock();
    }
    public Inventory(){
        this(new ArrayList<>(), new ArrayList<>());
    }
    public List<PDF> getPdfList() {
        lock.lock();
        try {
            return Collections.unmodifiableList(new ArrayList<>(pdfList));
        } finally {
            lock.unlock();
        }
    }

    public List<Inventory> getSubInventories() {
        lock.lock();
        try {
            return Collections.unmodifiableList(new ArrayList<>(subInventories));
        } finally {
            lock.unlock();
        }
    }

    public void addPdf(PDF pdf) {
        lock.lock();
        try {
            pdfList.add(pdf);
        } finally {
            lock.unlock();
        }
    }

    public void addSubInventory(Inventory inventory) {
        lock.lock();
        try {
            subInventories.add(inventory);
        } finally {
            lock.unlock();
        }
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();
        appendTo(result, 0, "Inventory");
        return result.toString();
    }

    private void appendTo(StringBuilder result, int depth, String title) {
        List<PDF> pdfs;
        List<Inventory> children;
        lock.lock();
        try {
            pdfs = new ArrayList<>(pdfList);
            children = new ArrayList<>(subInventories);
        } finally {
            lock.unlock();
        }

        String indent = "  ".repeat(depth);
        result.append(indent).append(title);

        if (pdfs.isEmpty() && children.isEmpty()) {
            result.append(" (vuoto)");
            return;
        }

        for (PDF pdf : pdfs) {
            result.append(System.lineSeparator())
                    .append(indent).append("  - ").append(pdf).append("\n");
        }

        for (int i = 0; i < children.size(); i++) {
            result.append(System.lineSeparator()).append("\n\n");
            children.get(i).appendTo(
                    result,
                    depth + 1,
                    "Sotto-inventario " + (i + 1));
        }
    }
}