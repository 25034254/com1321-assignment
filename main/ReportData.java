/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

/**
 *
 * @author rammb
 */

public class ReportData {
    private String code, name, category, warranty, supplier;
    private double price;
    private int stockLevel;
    public String getCode(){return code;} public void setCode(String c){code=c;}
    public String getName(){return name;} public void setName(String n){name=n;}
    public String getCategory(){return category;} public void setCategory(String c){category=c;}
    public String getWarranty(){return warranty;} public void setWarranty(String w){warranty=w;}
    public double getPrice(){return price;} public void setPrice(double p){price=p;}
    public int getStockLevel(){return stockLevel;} public void setStockLevel(int s){stockLevel=s;}
    public String getSupplier(){return supplier;} public void setSupplier(String s){supplier=s;}
}