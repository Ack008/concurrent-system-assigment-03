package org;
import org.model.*;
import org.view.api.View;
import org.view.implementation.SwingView;
import org.controller.Controller;
import org.controller.Monitor;
public class Main {
    public static void main(String[] args) {
        System.out.println("Hello World!");
        Monitor monitor = new Monitor();
        // Create a SwingView instance
        View view = new SwingView(monitor);
        // Create an Inventory instance
        Controller controller = new Controller(view, monitor);
        controller.searchPath("src/main/resources/working-directory");
    }
    
}
