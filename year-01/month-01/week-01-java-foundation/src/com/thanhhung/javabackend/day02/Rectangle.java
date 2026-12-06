package com.thanhhung.javabackend.day02;

public class Rectangle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// 1. Input
        double length = 8.5;
        double width = 4.2;

        // 2. Process
        double area = length * width;
        double perimeter = 2 * (length + width);

        // 3. Output
        System.out.println("Length: " + length);
        System.out.println("Width: " + width);
        System.out.println("Area: " + area);
        System.out.println("Perimeter: " + perimeter);
	}

}
