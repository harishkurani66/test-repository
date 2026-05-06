package com.example;

public class A {
    A(int x){
        System.out.println(x);
    }
    A(double y){
        System.out.println(y);
    }
    A(String z){
        System.out.println(z);
    }

    public static void main(String[] args) {
        A a1 = new A(100);
        A a2 = new A(10.0);
        A a3 = new A("mike");


    }
}