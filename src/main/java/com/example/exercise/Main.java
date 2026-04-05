package com.example.exercise;


import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
        // Exercise 1

        // List<String> names = new ArrayList<>();
        // names.add("Bernardo");
        // names.add("Julia");
        // names.add("Joao");
        //
        // for(int i = 0; i < names.size(); i ++){
        //     System.out.println((i +1) + " - " + names.get(i));
        // }

        // Exercise 2

        // List<String> names = new ArrayList<>();
        // Scanner scanner = new Scanner(System.in);
        //
        // for ( int i = 0; i < 3; i++ ){
        //     System.out.println("Insert a name: ");
        //     String name = scanner.nextLine();
        //
        //     names.add(name);
        // }
        // System.out.println( "\nYour list is: ");
        //
        // for (int j = 0; j < names.size(); j++) {
        //     System.out.println( (j + 1)+ " - "+ names.get(j));
        // }

        // Exercise 3
        /*
        List<String> names = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        names.add("Bernardo");
        names.add("Viktor");
        names.add("Clara");
        names.add("Julia");



        boolean found = false;

        while (!found){
            System.out.println("Search for a name: ");
            String name = scanner.nextLine(); // if the loop depends on a value, that value must be in the loop.

            if (names.contains(name)){
                System.out.println("The name exists on the list: " + name);
                found = true;
            } else{
                System.out.println("Your name is incorrect\n Try again: ");
                scanner.nextLine();
            }

        }
        scanner.close();

        */

        //Exercise 4 & 5 Level 2

        /* List<Product> products = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        for (int i = 0; i < 2; i++){
            if ( i == 0){
                System.out.println("Enter a name for the product: ");
            } else {
                System.out.println("Enter a name for the second product: ");
            }
            String name = scanner.nextLine();
            if ( i == 0){
                System.out.println("Enter a price for that product: ");
            } else {
                System.out.println("Enter a price for the second product: ");
            }
            double price = scanner.nextDouble();
            scanner.nextLine();

            Product product = new Product( name, price);
                    products.add(product);
        }

        for (int i = 0; i < products.size(); i++) {
            System.out.println((i + 1) + " - " + products.get(i).name + " - " + products.get(i).price);
        }*/
        List<Product> products = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        for (int i = 0; i < 5; i++){
            System.out.println("Insert the product name: ");
            String name = scanner.nextLine();


            System.out.println("Insert the price related: ");
            double price = scanner.nextDouble();
            scanner.nextLine();

            Product product = new Product(name,price);
            products.add(product);
        }
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).price > 10){
                System.out.println((i + 1) + " - " + products.get(i).name + " - " + products.get(i).price);
            }
        }
        System.out.println("Quantity of items on the list: " + products.size());



    }
    public static class Product {
        String name;
        double price;
        boolean higher10;

        public Product(String name, double price) {
            this.name = name;
            this.price = price;

        }
    }




}
