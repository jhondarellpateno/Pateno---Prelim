/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pateño.prelim;

import java.util.Scanner;

/**
 *
 * @author PC 17
 */
public class PateñoPrelim {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        double ammount;
        double rate;
        
        System.out.print("Enter principal amount: ");
        ammount = sc.nextDouble();
        System.out.print("Enter annual interest rate (%): ");
        rate = sc.nextDouble();
        System.out.print("\n");
        
        float interest = (float)(ammount * rate) / 100;
        
        System.out.printf("Interest for one year: %.2f", interest);
    }
    
}
