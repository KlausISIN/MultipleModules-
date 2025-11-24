package com.shop.user;

public record User(long id , String name, String email) {
        @Override
        public String toString() {
            return "user[id=" + id + ", name='" + name + "', email='" + email + "']";
        }
    }

