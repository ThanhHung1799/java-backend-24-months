package com.thanhhung.javabackend.day02;

public class ConstantExample {
	// Class-level constants
    public static final int MAX_USER = 100;
    public static final int MIN_PASSWORD_LENGTH = 8;
    public static final int DEFAULT_PORT = 8080;
    public static final double PI = Math.PI;
    public static final int MAX_LOGIN_ATTEMPTS = 5;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("==========================================");
        System.out.println("          SYSTEM CONFIGURATION");
        System.out.println("==========================================");

        System.out.printf("%-25s : %d%n", "MAX_USER", MAX_USER);

        System.out.printf("%-25s : %d%n",
                "MIN_PASSWORD_LENGTH", MIN_PASSWORD_LENGTH);

        System.out.printf("%-25s : %d%n",
                "DEFAULT_PORT", DEFAULT_PORT);

        System.out.printf("%-25s : %.5f%n", "PI", PI);

        System.out.printf("%-25s : %d%n",
                "MAX_LOGIN_ATTEMPTS", MAX_LOGIN_ATTEMPTS);

        System.out.println("==========================================");
	}

}
