package com.example;

public class app {
    public static void main(String[] args) {
        System.out.println("Hello from Maven CI Pipeline!");
        System.out.println("Build successful on Jenkins");
    }
    
    public String getMessage() {
        return "Hello from Maven CI Pipeline!";
    }
}