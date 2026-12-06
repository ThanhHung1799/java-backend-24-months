package com.thanhhung.javabackend.day02;

public class EmployeeInformation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String fullName = "Bui Thanh Hung";
        int birthYear = 1994;
        double experience = 5.5;
        boolean learningJava = true;

        int currentYear = 2026;
        int age = currentYear - birthYear;

        System.out.println("Full name: " + fullName);
        System.out.println("Age: " + age);
        System.out.println("Experience: " + experience);
        System.out.println("Learning Java: " + learningJava);

	}

}
