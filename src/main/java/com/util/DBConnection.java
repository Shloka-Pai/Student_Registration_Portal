package com.util;

import java.util.ArrayList;
import java.util.List;

import com.model.Student;

public class DBConnection {

	//loose coupling 
    private static List<Student> products = new ArrayList<>();

    static {
        products.add(new Student(1, "Laptop", 50000));
        products.add(new Student(2, "Mouse", 500));
        products.add(new Student(3, "Keyboard", 1200));
    }

    public static void addProduct(Student p) {
        products.add(p);
        System.out.println("new product added");
    }

    public static List<Student> getAllProducts() {
        return products;
    }
}