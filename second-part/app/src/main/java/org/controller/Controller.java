package org.controller;
import io.reactivex.rxjava3.core.*;
import java.util.Optional;
import org.model.*;
import org.view.api.View;
import java.nio.file.*;
import java.util.Optional;
import java.util.List;
import java.io.File;
import java.io.IOException;
import java.util.LinkedList;
import java.util.Map;
import java.util.HashMap;
public class Controller {
    private final View view;
    private final Monitor monitor;
    /**
     * A class representing an observable object in the controller.
     */
    private class ObservableObject{
        private final Inventory parent;
        private final Optional<Inventory> inventory;
        private final Optional<PDF> pdf;
        public boolean isPDF() {return pdf.isPresent();}
        public boolean isInventory() {return inventory.isPresent();}
        ObservableObject(Inventory inventory, Inventory parent){
            this.parent = parent;
            pdf = Optional.empty();
            this.inventory = Optional.of(inventory); 
        }
        ObservableObject(PDF pdf, Inventory parent){
            this.parent = parent;
            inventory = Optional.empty();
            this.pdf = Optional.of(pdf);
        }
        public Optional<PDF> getPDF() {return Optional.of(pdf.get());}
        public Optional<Inventory> getInventory() {return Optional.of(inventory.get());}
        public Inventory getParent() {return parent;}
    }
    /**
     * Constructor for the Controller class.
     * @param view The view to be used by the controller.
     * @param monitor The monitor to be used by the controller.
     */
    public Controller(final View view, final Monitor monitor) {
        this.view = view;
        this.monitor = monitor;
    }
    /**
     * Searches for PDF files in the specified root directory and its subdirectories.
     * @param root The root directory to start the search from.
     */
    public void searchPath(String root) {
        Path pathObj = Path.of(root);
        if(!Files.exists(pathObj)) {
            throw new IllegalArgumentException("Path does not exist: " + root);
        }
        Observable<ObservableObject> source = Observable.create(emitter -> {
            new Thread(() ->{
                List<String> pathsQueue = new LinkedList<>();
                pathsQueue.addLast(root);
                Map<String, Inventory> inventoryMap = new HashMap<>();
                inventoryMap.put(root, new Inventory());
                view.notifyAddInventory(inventoryMap.get(root));
                while (!pathsQueue.isEmpty() && !monitor.isStopRequested()) {
                    String currentPath = pathsQueue.removeFirst();
                    Inventory inventory = inventoryMap.get(currentPath);
                    File directory = new File(currentPath);
                    String[] entries = directory.list();
                    for (String entry : entries) {
                        if (monitor.isStopRequested()) {
                            emitter.onComplete();
                            return;
                        }
                        try {
                            Thread.sleep(2000);
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                        }
                        File child = new File(directory, entry);
                        if(child.isDirectory()){
                            inventoryMap.put(child.getAbsolutePath(), new Inventory());
                            pathsQueue.addLast(child.getAbsolutePath());
                            emitter.onNext(new ObservableObject(inventoryMap.get(child.getAbsolutePath()), inventory));
                        }
                        else if(entry.endsWith(".pdf")){
                            emitter.onNext(new ObservableObject(PDF.fromPath(child), inventory));
                        }
                    }
                }
                emitter.onComplete();
            }).start();
        });

        source.subscribe((s) -> {
           if(s.isPDF()){
                PDF pdf = s.getPDF().get();
                Inventory parent = s.getParent();
                view.notifyAddPdf(pdf, parent);
           } else if (s.isInventory()){
                Inventory inventory = s.getInventory().get();
                Inventory parent = s.getParent();
                view.notifyAddSubInventory(inventory, parent);
           } 
        });
    }

}
