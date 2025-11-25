package com.shop.app;

import com.shop.user.UserRepository;
import com.shop.user.User;
import com.shop.inventory.Inventory;
import com.shop.inventory.item;

public class ShopMain {
    public static void main(String[] args) {
        System.out.println("=== Shop Application ===\n");

        UserRepository userRepository = new UserRepository();
        Inventory inventory = new Inventory();
    }
}
