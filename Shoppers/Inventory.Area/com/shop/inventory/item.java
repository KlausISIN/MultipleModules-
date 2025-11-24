package com.shop.inventory;

public record item(long id, String name, double price, int stock) {
   @Override
   public String toString() {
       return String.format("item[id=%d, name='%s', price=%.2f, stock=%d]",
               id, name , price ,  stock);

       }
   }




