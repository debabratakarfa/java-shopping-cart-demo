package com.expresscom;

public class HelloWorld {
    // Every Java app starts with a main method
    // Similar to index.php or app.js as entry point
    public static void main(String[] args) {
        System.out.println("Hello, Java!");
        
        // Unlike PHP or JS, you must declare types
        String name = "Developer";
        int experience = 15;
        
        System.out.println(name + " has " + experience + " years");
    }
}
