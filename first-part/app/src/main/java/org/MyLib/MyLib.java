package org.MyLib;
import io.vertx.core.*;
public interface MyLib {
    Future<Inventory> getInventory(String path);
}
