package org.virtualThreads;
import org.MyLib.*;

import io.vertx.core.VerticleBase;
import io.vertx.core.Vertx;
import io.vertx.core.Future;
/**
 * Main
 */
public class Main {

    public static void main(String args[]){
        String path = "/home/francesco/concurrent-system/concurrent-system-assigment-03/first-part/app/src/main/resources/working-directory";
        VirtualThreadsLib myLib = new VirtualThreadsLib();
        Inventory inventory = myLib.getPFDInventory(path);
        System.out.println("Inventory: " + inventory);
    }
    
}
    