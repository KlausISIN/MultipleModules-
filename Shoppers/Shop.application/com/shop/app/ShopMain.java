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

        System.out.println("Adding Users...");
        userRepository.addUser("Namanya Daniel","Na.Dan@gmail.com");
        userRepository.addUser("Calton","cal.365@gmail.com");
        userRepository.addUser("klaus Isingoma","klaus.gma2@gmail.com");

        System.out.println("\nAdding Items to the Inventory...");
        inventory.addItem("Laptop",9000000,9);
        inventory.addItem("Smartphone",7800000,15);
        inventory.addItem("Headphones",1500000,25);
        inventory.addItem("CPU Monitor",3000000,10);

        System.out.println("\n" + "=".repeat(50));
        System.out.println("           ALL USERS IN THE SYSTEM");
        System.out.println("=".repeat(50));
        for (User user : userRepository.getAllUsers()) {
            System.out.println("• " + user);

        }
        System.out.println("\n" + "=".repeat(50));
        System.out.println("         CURRENT INVENTORY ITEMS");
        System.out.println("=".repeat(50));
        for (item item : inventory.getItems()) {
            System.out.println("• " + item);

        }
        System.out.println("\n" + "=".repeat(50));
        System.out.println("Shop Process Successful");
    }
}
