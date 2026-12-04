package com.pluralsight.Models;

import com.pluralsight.Enums.Taco.TacoSize;
import com.pluralsight.Models.Products.Product;
import com.pluralsight.Persistence.Receipt;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Order {

private List<Product> Items;

    public Order(List<Product> items) {
        Items = new ArrayList<>(items);
    }

    public List<Product> getItems() {
        return Items;
    }

    public void setItems(List<Product> items) {
        Items = items;
    }

    public boolean canCheckOut(){
       if(Items.size()==0){
           return false;
       }
       return true;
    }

    public double getPrice(){
        double total = 0;
        for (Product item : Items) {
            total += item.getPrice();
        }
        return total;
    }

    public String getDetails() {
        StringBuilder details = new StringBuilder();

        for (Product item : Items) {
            details.append(item.getDetails()).append("\n\n");
        }

        return details.toString();
    }

    public Receipt getReceipt() {
        return new Receipt(LocalDateTime.now(), getDetails(), getPrice());
    }

    public void addItem(Product item) {
        Items.add(item);
    }


}
