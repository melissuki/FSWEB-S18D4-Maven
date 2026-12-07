package com.workintech.s18d1.util;

import com.workintech.s18d1.entity.Burger;
import com.workintech.s18d1.exceptions.BurgerException;
import org.springframework.http.HttpStatus;

public class BurgerValidation {
    public static void checkId(long id) {
        if (id <= 0) {
            throw new BurgerException("Id 0'dan büyük olmalı: " + id, HttpStatus.BAD_REQUEST);
        }
    }

    public static void checkName(String name) {
        if (name == null || name.isBlank()) {
            throw new BurgerException("Burger ismi boş olamaz", HttpStatus.BAD_REQUEST);
        }
    }

    public static void checkPrice(Double price) {
        if (price == null || price <= 0) {
            throw new BurgerException("Fiyat 0'dan büyük olmalı", HttpStatus.BAD_REQUEST);
        }
    }

    public static void validateNewBurger(Burger burger) {
        checkName(burger.getName());
        checkPrice(burger.getPrice());
    }
}
