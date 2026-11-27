package org.virtualThreads;
import org.MyLib.*;

import io.vertx.core.VerticleBase;
import io.vertx.core.Vertx;
import io.vertx.core.Future;
/**
 * Main
 */
class VerticleWithPromise extends VerticleBase {
    @Override
    public Future<?> start() throws Exception {
        String path = "/home/francesco/concurrent-system/concurrent-system-assigment-03/first-part/app/src/main/resources/working-directory";
        MyLib myLib = new VirtualThreadsLib();
        return myLib.explore(path).onComplete(ar -> {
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
        vertx.deployVerticle(new VerticleWithPromise()).onComplete(ar -> {
            if (ar.succeeded()) {
                System.out.println("Verticle deployed successfully.");
            } else {
                System.err.println("Failed to deploy verticle: " + ar.cause());
            }
            vertx.close().onFailure(Throwable::printStackTrace);

        });
    }
    
}
    