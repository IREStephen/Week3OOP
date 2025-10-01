package org.example;

import java.lang.reflect.Constructor;
import java.util.Scanner;

public class MainApp {
    public static void main(String[] args)
    {
    Scanner scan = new Scanner(System.in);

    System.out.println("Please enter your first number:\n");
    int firstNum = scan.nextInt();
    System.out.println("Please enter your second number:\n");
    int secondNum = scan.nextInt();

    Caculator calc = new Caculator();
    int result = calc.add(firstNum, secondNum);
    System.out.println("The result is: " + result);
    }
}
