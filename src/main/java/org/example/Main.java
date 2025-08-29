package org.example;

import io.javalin.Javalin;
import org.example.controller.ItemController;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Javalin app= Javalin.create(
                config -> {}
        ).start(7000);

        new ItemController(app);
    }
}