package com.products;
import java.util.*;
public class Books extends Products{
    private String catagory;

    Books(int id,String name,double price,String catagory){
        super(id, name, price);
        this.catagory=catagory;
    }

    @Override
    public List<String> show(){
        List<String> details=super.show();
        details.add(catagory);
        return details;
    }
}
