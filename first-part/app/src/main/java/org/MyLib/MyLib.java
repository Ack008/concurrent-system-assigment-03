package org.MyLib;
import io.vertx.core.Future;
public interface MyLib {
    Future<Inventory> explore(String path);
}
