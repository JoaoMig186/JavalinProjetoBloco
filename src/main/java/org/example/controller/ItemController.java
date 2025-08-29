package org.example.controller;

import io.javalin.Javalin;
import org.example.model.Item;
import org.example.service.ItemService;
import org.example.view.ItemView;

import java.util.HashMap;
import java.util.Map;

public class ItemController {
    private final ItemService service = new ItemService();

    public ItemController(Javalin app){
        app.get("/items", ctx ->
            ctx.html(ItemView.renderList(service.listar()))
        );

        app.get("items/new", ctx ->
            ctx.html(ItemView.renderForm(new HashMap<>()))
        );

        app.post("/items", ctx ->{
            String name= ctx.formParam("name");
            String description = ctx.formParam("description");
            service.addItem(name, description);
            ctx.redirect("/items");
        });

        app.get("/items/edit/{id}", ctx -> {
            int id = ctx.pathParamAsClass("id", Integer.class).get();
            Item item=service.findById(id);
            if(item!=null){
                Map<String, Object> model = new HashMap<>();
                model.put("id", item.getId());
                model.put("name", item.getName());
                model.put("description", item.getDescription());
                ctx.html(ItemView.renderForm(model));
            } else {
                ctx.status(404).result("Item não encontrado");
            }
        });

        app.post("items/edit/{id}", ctx -> {
            int id = ctx.pathParamAsClass("id", Integer.class).get();
            String name = ctx.formParam("name");
            String description = ctx.formParam("description");
            service.updateItem(id, name, description);
            ctx.redirect("/items");
        });
    }

}
