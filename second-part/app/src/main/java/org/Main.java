package org;
import org.model.*;
import org.view.api.View;
import org.view.implementation.SwingView;
import org.controller.Controller;
public class Main {
    public static void main(String[] args) {
        System.out.println("Hello World!");
        // Create a SwingView instance
        View view = new SwingView();
        // Create an Inventory instance
        Controller controller = new Controller(view);
        controller.searchPath("src/main/resources/working-directory");
    }
    
}
