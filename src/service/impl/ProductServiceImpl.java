package service.impl;

import models.Cart;
import models.Products;
import service.ProductService;

import java.util.List;
import java.util.Scanner;

public class ProductServiceImpl implements ProductService {
    @Override
    public List<Products> viewAllProducts(List<Products> products) {
        if(products.isEmpty()){
            System.out.println("No products have been added");
        }
        return products;
    }

    @Override
    public String addProduct(Products products) {
        products.productsList.add(products);
        products.setId(products.productsList.getLast().getId() + 1);
        return "Product successfully added";
    }

    @Override
    public void removeProduct(List<Products> products, int id) {
        boolean productExists = false;
        for(Products pd : products){
            if(id == pd.getId()){
                products.remove(pd);
                productExists = true;
                System.out.println("Product successfully removed");
            }
        }
        if(!productExists){
            System.out.println("Product not found");
        }
    }

    @Override
    public int getTotalProducts(List<Products> products) {
        int productCount = 0;
        for(Products pd : products){
            productCount++;
        }
        return productCount;
    }

    @Override
    public void UpdateProduct(List<Products> products, int id) {
        boolean productExists = false;
        for(Products pd : products){
            if(id == pd.getId()){
                Scanner scan = new Scanner(System.in);
                productExists = true;
                boolean valid = false;
                System.out.println("Enter the field of the product you want to update : ");
                while (!valid){
                    String field = scan.next();
                    String field2 = field.toLowerCase();
                    if(field2.equals("name")){
                        valid = true;
                        System.out.println("Enter the new name of the product : ");
                        String name = scan.next();
                        pd.setProductName(name);
                    }else if(field2.equals("price")){
                        valid = true;
                        System.out.println("Enter the new price of the product : ");
                        double price = scan.nextInt();
                        pd.setPrice(price);
                    }else if(field2.equals("description")){
                        valid = true;
                        System.out.println("Enter the new description of the product : ");
                        String description = scan.next();
                        pd.setDescription(description);
//                    }else if(field2.equals("category")){
//                        valid = true;
//                        System.out.println("Enter the new category of the price of the product : ");
//                        String cat = scan.next();
//
//                        pd.setPrice(price);
//                    }else if(field2.equals("price")){
//                        valid = true;
//                        System.out.println("Enter the new name of the price of the product : ");
//                        double price = scan.nextInt();
//                        pd.setPrice(price);
                    }else {
                        System.out.println("Invalid input");
                    }
                }
            }
        }
        if(!productExists){
            System.out.println("Product not found");
        }
    }
}
