/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.cumlaude;

/**
 *
 * @author ZWONAKA
 */


import java.util.Scanner ;
public class CumLaude {

    public static void main(String[] args) {
       
        
        Scanner input = new Scanner(System.in);
        
       
         double marks;
         System.out.println("Enter ur average");
         marks = input.nextDouble();
         
          if ( marks <= 75 ){
            System.out.println("U did not get cum laude");}
    else { 
        System.out.println("u did not get cum laude");}
            
            
          
            
            
    
    }
}
