package com.example;

public class Product {
    

    private String name;
    private String sku;
    private double price;
    private int stock;

    public Product(String name, String sku, double price, int stock){
        this.name = name;
        this.price = price;
        this.sku = sku;
        this.stock = stock;
    }

    public String getName(){
        return name;
    }

    public String getSku(){
        return sku;
    }

    public int getStock(){
        return stock;
    }

    public double getPrice(){
        return price;
    }

    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        } else {
            System.out.println("Digita un precio positivo");
        }
    }

    public void setStock(int stock) {
        if (stock >= 0) {
            this.stock = stock;
        } else {
            System.out.println("DIGITA UNA CANTIDAD VALIDA");
        }
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public String toString(){
        
        String print = "producto; " + name +
        " | Precio: "+ price + 
        " | Disponible: " + stock + 
        " unidades | SKU: "+ sku);
        return print;
    }

}

