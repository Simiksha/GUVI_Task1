package GUVI_Task1;

import java.util.Scanner;
public class Discount {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter purchase amount: ");
        Integer amount = s.nextInt();
        Integer discount;
        
        if(amount < 500)
        {
            System.out.println("Final amount : " + amount);
        }
        
        if(amount>=500 && amount<=1000)
        {
            discount = amount * 10 / 100;
            amount = amount - discount;
            System.out.println("Final amount : " + amount);
        }
        if(amount>1000){
            
            discount = amount * 20 / 100;
            amount = amount - discount;
            System.out.println("Final amount : " + amount);
        }
    }
}
