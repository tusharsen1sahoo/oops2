package com.products;
import java.util.*;
public class Electronics extends Products{
    private String catagory;
    private int warrenty;

    Electronics(int id,String name,double price,String catagory,int warrenty){
        super(id, name, price);
        this.catagory=catagory;
        this.warrenty=warrenty;
    }

    @Override
    public List<String> show(){
            List<String> details=super.show();
            details.add(catagory);
            details.add(Integer.toString(warrenty));
           return details;
    }

}
