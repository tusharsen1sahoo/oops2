package com.products;
import java.util.*;

public class Main {
    public static void main(String[] args) {
         List<Products>products=new ArrayList<>();

        products.add(new Books(1,"Azadi",400,"Book"));
        products.add(new Electronics(2,"SmartPhone",5000,"Elecronics",4));
        products.add(new Books(3,"Gita",300,"Book"));

        for(Products item:products){
            List<String>s;
            s=item.show();
            System.out.println(s);

        }

    }
}
