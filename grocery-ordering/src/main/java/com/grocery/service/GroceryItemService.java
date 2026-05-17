package com.grocery.service;

import com.grocery.entity.GroceryItem;
import com.grocery.repository.GroceryItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class GroceryItemService {

    @Autowired
    private GroceryItemRepository groceryItemRepository;

    public List<GroceryItem> getAllItems() {
        return groceryItemRepository.findAll();
    }

    public GroceryItem getItemById(Long id) {
        return groceryItemRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Grocery item not found with id: " + id));
    }

    public GroceryItem createItem(GroceryItem item) {
        return groceryItemRepository.save(item);
    }

    public GroceryItem updateItem(Long id, GroceryItem item) {
        GroceryItem existing = getItemById(id);
        existing.setName(item.getName());
        existing.setCategory(item.getCategory());
        existing.setPrice(item.getPrice());
        existing.setQuantity(item.getQuantity());
        return groceryItemRepository.save(existing);
    }

    public void deleteItem(Long id) {
        groceryItemRepository.deleteById(id);
    }
}