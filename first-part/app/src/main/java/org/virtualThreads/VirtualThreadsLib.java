package org.virtualThreads;
import org.MyLib.*;

import java.io.IOException;
import java.nio.file.FileSystem;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;
import java.util.List;
import java.util.ArrayList;
import java.io.File;
import java.net.URL;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import io.vertx.core.*;
public class VirtualThreadsLib implements MyLib {
    @Override 
    public Future<Inventory> explore(String path) {
        Promise<Inventory> promise = Promise.promise();
        Thread.startVirtualThread(() -> {
            try {
                Inventory inventory = exploreBlocking(path);
                promise.complete(inventory);
            } catch (Exception e) {
                promise.fail(e);    
            }
        });
        return promise.future();
    }
    private Inventory exploreBlocking(String path) {
        Path pathObj = Path.of(path);
        if(!Files.exists(pathObj)) {
            throw new IllegalArgumentException("Path does not exist: " + path);
        }
        Inventory inventory = new Inventory();
        File directory = new File(path);
        String[] entries = directory.list();
        List<Thread> threads = new ArrayList<>();
        for (String entry : entries) {
            File child = new File(directory, entry);
            threads.add(Thread.startVirtualThread(() -> computeFile(Path.of(child.getPath()), inventory))); 
        }
        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        return inventory;
    }

    private void computeFile(Path path, Inventory inventory) {
        if(Files.isDirectory(path)) {
            inventory.addSubInventory(exploreBlocking(path.toString()));
        } else if(path.toString().endsWith(".pdf")) {
            inventory.addPdf(getPDF(path));
        }
    }

    private PDF getPDF(Path path) {
        try {
            File file = path.toFile();
            PDDocument document = Loader.loadPDF(file);
            int numberOfPages = document.getNumberOfPages();
            document.close();
            return new PDF(file.getName(), file.getAbsolutePath(), numberOfPages);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }
}
