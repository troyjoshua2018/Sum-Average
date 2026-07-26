/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.sumaverage;

/**
 *
 * @author troyj
 */
import java.util.Scanner;

public class SumAverage {

    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        System.out.println("Enter first number:");
        int num1 = input.nextInt();
        System.out.println("Enter second number:");
        int num2 = input.nextInt();
        
        int sum = num1 + num2;
        double average = sum/2.0;
        
        System.out.println("Sum =" + sum);
        System.out.println("Average =" + average);
    }
}
