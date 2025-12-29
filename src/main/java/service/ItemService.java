package com.example.inventoryapp.service;

import com.example.inventoryapp.model.Item;
import com.example.inventoryapp.repository.ItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ItemService {

    private final ItemRepository repo;

    public ItemService(ItemRepository repo) {
        this.repo = repo;
    }

    public Item addItem(Item item) {
        return repo.save(item);
    }

    public List<Item> getAllItems() {
        return repo.findAll();
    }

    public Item updateItem(Long id, Item item) {
        item.setId(id);
        return repo.save(item);
    }

    public void deleteItem(Long id) {
        repo.deleteById(id);
    }
}
