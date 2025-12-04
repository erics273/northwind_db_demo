package com.pluralsight.models;

public class Product {

    //properties that could be on a product
    String productName;
    double UnitPrice;
    int UnitsInStock;

    //constructor to create an instance of the product
    public Product(String productName, double unitPrice, int unitsInStock) {
        this.productName = productName;
        UnitPrice = unitPrice;
        UnitsInStock = unitsInStock;
    }

    public String getProductName() {
        return productName;
    }

    //to String to print out the product details
    @Override
    public String toString() {
        return "Product{" +
                "productName='" + productName + '\'' +
                ", UnitPrice=" + UnitPrice +
                ", UnitsInStock=" + UnitsInStock +
                '}';
    }
}
