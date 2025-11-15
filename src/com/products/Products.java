package com.products;
import java.util.*;
public class Products {
    private int id;
    private String name;
    private double price;
    Products(int id,String name,double price){
        this.id=id;
        this.name=name;
        this.price=price;
    }
    public List<String> show(){
        List<String> details=new ArrayList<>();
        details.add(Integer.toString(id));
        details.add(name);
        details.add(Double.toString(price));
         return details;
    }
}
