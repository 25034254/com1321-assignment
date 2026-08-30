/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

/**
 *
 * @author rammb
 */
import java.util.ArrayList; import java.util.Scanner;
public class Products {
    static ArrayList<ReportData> productList = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    public static void DisplayMenu(){
        System.out.println("\nPlease select one of the following menu items:");
        System.out.println("(1) Capture a new product.\n(2) Search for a product.\n(3) Update a product.\n(4) Delete a product.\n(5) Print report.\n(6) Exit Application.");
        System.out.print(">> ");
    }
    public static void CaptureProduct(){
        System.out.println("\nCAPTURE A NEW PRODUCT\n************************");
        ReportData p=new ReportData();
        System.out.print("Enter the product code: "); p.setCode(sc.nextLine());
        System.out.print("Enter the product name: "); p.setName(sc.nextLine());
        while(true){
            System.out.println("Select the product category:\nDesktop Computer - 1\nLaptop - 2\nTablet - 3\nPrinter - 4\nGaming Console - 5");
            System.out.print("\nProduct Category >> "); String ch=sc.nextLine();
            if(ch.equals("1")){p.setCategory("Desktop Computer");break;}
            else if(ch.equals("2")){p.setCategory("Laptop");break;}
            else if(ch.equals("3")){p.setCategory("Tablet");break;}
            else if(ch.equals("4")){p.setCategory("Printer");break;}
            else if(ch.equals("5")){p.setCategory("Gaming Console");break;}
            else System.out.println("Invalid category! Please re-enter (1-5).");
        }
        System.out.print("Indicate the product warranty. Enter (1) for 6 months or any other key for 2 years. ");
        String w=sc.nextLine(); p.setWarranty(w.equals("1")?"6 months":"2 years");
        System.out.print("Enter the price for "+p.getName()+" >> "); p.setPrice(Double.parseDouble(sc.nextLine()));
        System.out.print("Enter the stock level for "+p.getName()+" >> "); p.setStockLevel(Integer.parseInt(sc.nextLine()));
        System.out.print("Enter the supplier for "+p.getName()+" >> "); p.setSupplier(sc.nextLine());
        SaveProduct(p);
    }
    public static void SaveProduct(ReportData p){
        productList.add(p);
        System.out.println("Product details has been saved successfully!!!");
        System.out.print("Enter (1) to launch menu or any other key to exit ");
        if(!sc.nextLine().equals("1")) ExitApplication();
    }
    public static void SearchProduct(){
        System.out.print("\nPlease enter the product code to search: "); String code=sc.nextLine();
        for(ReportData p:productList){
            if(p.getCode().equalsIgnoreCase(code)){
                System.out.println("***************************************************************************");
                System.out.println("PRODUCT SEARCH RESULTS");
                System.out.println("***************************************************************************");
                System.out.println("PRODUCT CODE:             "+p.getCode());
                System.out.println("PRODUCT NAME:             "+p.getName());
                System.out.println("PRODUCT WARRANTY:         "+p.getWarranty());
                System.out.println("PRODUCT CATEGORY:         "+p.getCategory());
                System.out.println("PRODUCT PRICE:            R "+p.getPrice());
                System.out.println("PRODUCT STOCK LEVELS:     "+p.getStockLevel());
                System.out.println("PRODUCT SUPPLIER:         "+p.getSupplier());
                System.out.println("***************************************************************************");
                System.out.print("Enter (1) to launch menu or any other key to exit ");
                if(!sc.nextLine().equals("1")) ExitApplication(); return;
            }
        }
        System.out.println("The product cannot be located. Invalid Product");
        System.out.print("Enter (1) to launch menu or any other key to exit ");
        if(!sc.nextLine().equals("1")) ExitApplication();
    }
    public static void DeleteProduct(){
        System.out.print("\nPlease enter the product code to delete: "); String code=sc.nextLine();
        for(int i=0;i<productList.size();i++){
            if(productList.get(i).getCode().equalsIgnoreCase(code)){
                System.out.print("Are you sure you want to delete "+code+"? (y) Yes, (n) No ");
                if(sc.nextLine().equalsIgnoreCase("y")){
                    productList.remove(i); System.out.println("Product deleted successfully!!!");
                } else System.out.println("Delete cancelled.");
                System.out.print("Enter (1) to launch menu or any other key to exit ");
                if(!sc.nextLine().equals("1")) ExitApplication(); return;
            }
        }
        System.out.println("The product cannot be located. Invalid Product");
    }
    public static void UpdateProduct(){
        System.out.print("\nPlease enter the product code to update: "); String code=sc.nextLine();
        for(ReportData p:productList){
            if(p.getCode().equalsIgnoreCase(code)){
                System.out.print("Update the warranty? (y) Yes, (n) No "); 
                if(sc.nextLine().equalsIgnoreCase("y")){
                    System.out.print("Indicate the new warranty. Enter (1) for 6 months or any other key for 2 years. ");
                    String w=sc.nextLine(); p.setWarranty(w.equals("1")?"6 months":"2 years");
                }
                System.out.print("Update the product price? (y) Yes, (n) No ");
                if(sc.nextLine().equalsIgnoreCase("y")){
                    System.out.print("Enter the new price for "+p.getName()+" >> ");
                    p.setPrice(Double.parseDouble(sc.nextLine()));
                }
                System.out.print("Update the stock level? (y) Yes, (n) No ");
                if(sc.nextLine().equalsIgnoreCase("y")){
                    System.out.print("Enter the new stock level for "+p.getName()+" >> ");
                    p.setStockLevel(Integer.parseInt(sc.nextLine()));
                }
                System.out.println("Product details has been updated successfully!!!");
                System.out.print("Enter (1) to launch menu or any other key to exit ");
                if(!sc.nextLine().equals("1")) ExitApplication(); return;
            }
        }
        System.out.println("Product cannot be located.");
    }
    public static void PrintReport(){
        System.out.println("\nPRODUCT REPORT\n==========================================================================");
        double total=0; int count=0;
        for(ReportData p:productList){
            count++; System.out.println("PRODUCT "+count+"\n--------------------------------------------------------------------------");
            System.out.println("PRODUCT CODE >>         "+p.getCode());
            System.out.println("PRODUCT NAME >>         "+p.getName());
            System.out.println("PRODUCT CATEGORY >>     "+p.getCategory());
            System.out.println("PRODUCT WARRANTY >>     "+p.getWarranty());
            System.out.println("PRODUCT PRICE >>        "+p.getPrice());
            System.out.println("PRODUCT LEVEL >>        "+p.getStockLevel());
            System.out.println("PRODUCT SUPPLIER >>     "+p.getSupplier());
            System.out.println("--------------------------------------------------------------------------"); total+=p.getPrice();
        }
        System.out.println("==========================================================================");
        System.out.println("TOTAL PRODUCT COUNT: "+count);
        System.out.println("TOTAL PRODUCT VALUE: R "+total);
        if(count>0) System.out.println("AVERAGE PRODUCT VALUE: R "+(total/count));
        System.out.println("==========================================================================");
        System.out.print("Enter (1) to launch menu or any other key to exit ");
        if(!sc.nextLine().equals("1")) ExitApplication();
    }
    public static void ExitApplication(){System.out.println("Exiting application..."); System.exit(0);}
}
