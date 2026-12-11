package org.asynchronous;
import org.MyLib.*;
import io.vertx.core.Future;
import io.vertx.core.Vertx;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
class VerticleWithPromise extends io.vertx.core.AbstractVerticle {
    @Override
    public void start() {
        System.out.println("current working directory: " + System.getProperty("user.dir"));
        String path = "src/main/resources/working-directory";
        AsynchronousMyLib myLib = new AsynchronousMyLib(vertx);
        myLib.getPFDInventory(path).onComplete(ar -> {
            if (ar.succeeded()) {
                Inventory inventory = ar.result();
                System.out.println("Inventory: " + inventory);
            } else {
                System.err.println("Failed to explore inventory: " + ar.cause());
            }
        });
    }
}
public class Main {
    
    public static void main(String args[]){
        Vertx vertx = Vertx.vertx();
        vertx.deployVerticle(new VerticleWithPromise())
        .onComplete(ar -> {
            if (ar.succeeded()) {
                System.out.println("Verticle deployed successfully.");
            } else {
                System.err.println("Failed to deploy verticle: " + ar.cause());
            }

        });
    }
    
}
