package org.example.service;

import org.example.model.Item;

import java.util.ArrayList;
import java.util.List;

public class ItemService {
    private final List<Item> items = new ArrayList<>();
    private int nextId = 1;

    public ItemService(){
        addItem("Trator antigo", "Equipamento histórico da fazenda");
        addItem("Semente de café", "Variedade do Vale do Paraíba");
    }

    public void addItem(String name, String description){
        items.add(new Item(nextId++, name, description));
    }

    public List<Item> listar()
    {
        return items;
    }

    public Item findById(int id){
        return items.stream().filter(item -> item.getId()==id).findFirst().orElse(null);
    }

    public void updateItem(int id, String name, String description){
        Item item = findById(id);
        if(item != null){
            item.setName(name);
            item.setDescription(description);
        }
    }

    public void deleteItem(int id) {
        items.removeIf(item -> item.getId()==id);
    }
 }
