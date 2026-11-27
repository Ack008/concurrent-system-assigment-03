package org.asynchronous;
import org.MyLib.*;

import io.vertx.core.Future;
import io.vertx.core.Vertx;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
public class AsynchronousMyLib implements MyLib {
    private final Vertx vertx;
    public AsynchronousMyLib(Vertx vertx) {
        this.vertx = vertx;
    }
    @Override
    public Future<Inventory> explore(String path) {
        Inventory inventory = new Inventory();
        return vertx.fileSystem().readDir(path).compose(entries -> {
                List<Future<?>> futures = new ArrayList<>();
                for (String subPath : entries) {
                    File file = new File(subPath);
                    if (file.isDirectory()) {
                        futures.add(
                            explore(subPath)
                            .onSuccess(inventory::addSubInventory)
                        );
                    } else if (file.isFile() && file.getName().endsWith(".pdf")) {
                        futures.add(
                            readPdf(file)
                            .onSuccess(inventory::addPdf)
                        );
                    }
                }

                return Future.all(futures).map(inventory);
        });
    }
    private Future<PDF> readPdf(File file) {
        return this.vertx.executeBlocking(() ->{
            PDF pdf = PDF.fromPath(file);
            if (pdf != null) {
                return pdf;
            } else {
                throw new RuntimeException("Failed to read PDF: " + file.getAbsolutePath());
            }
        });
    }
}
