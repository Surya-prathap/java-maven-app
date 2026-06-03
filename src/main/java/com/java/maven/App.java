package com.java.maven;

import com.java.maven.model.Product;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        Product product1 = Product.builder()
                .id(101)
                .name("Laptop")
                .maxRetailPrice(45000)
                .discountPercentage(18)
                .company("Dell")
                .category("Laptop")
                .manufacturedYear(2025)
                .build();

        System.out.println(product1);
        System.out.println( "Hello World!" );
    }
}
