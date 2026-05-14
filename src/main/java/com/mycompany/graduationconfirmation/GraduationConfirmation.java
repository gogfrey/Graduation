/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.graduationconfirmation;

/**
 *
 * @author 25032719
 */
import java.util.Scanner;
public class GraduationConfirmation{
    public static void main(String[]args){
        Scanner input =new Scanner(System.in);
        System.out.println("Enter your percentage marks: ");
        double per ;
        per = input.nextDouble();
       
        if(per>=90){
            System.out.println("Congradulations you are graduating with Surna Com lauda ");
        }else if(per>=80){
            System.out.println("Congradulations you are graduating with Magma Cum lauda");
        }else if(per>=75){
            System.out.println("Congradulations you are graduating with a Cum lauda");
            input.close();
            
        }
    }
}