/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.main;

import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("BRIGHT FUTURE TECHNOLOGIES APPLICATION\n****************************************");
        System.out.print("Enter (1) to launch menu or any other key to exit ");
        if(!sc.nextLine().equals("1")){Products.ExitApplication();}
        while(true){
            Products.DisplayMenu(); String c=sc.nextLine();
            switch(c){
                case "1": Products.CaptureProduct(); break;
                case "2": Products.SearchProduct(); break;
                case "3": Products.UpdateProduct(); break;
                case "4": Products.DeleteProduct(); break;
                case "5": Products.PrintReport(); break;
                case "6": Products.ExitApplication(); break;
                default: System.out.println("Invalid menu option."); break;
            }
        }
    }
}
