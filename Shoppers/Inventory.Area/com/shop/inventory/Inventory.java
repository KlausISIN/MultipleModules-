package com.shop.inventory;

import java.util.ArrayList;
import java.util.List;

public class Inventory {
    private final List<item> items = new ArrayList<>();
    private long nextId = 1;

    public item addItem(String name, double price , int stock ) {
        item item = new item(nextId++, name, price, stock);
        items.add(item);
        return item;
    }
    public List<item> getItems() {
        return List.copyOf(items);
    }

    }

