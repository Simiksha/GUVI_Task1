package GUVI_Task1;

import java.util.Scanner;
public class SmallestNumber {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter Number 1: ");
        Integer n1 = s.nextInt();
        System.out.println("Enter Number 2: ");
        Integer n2 = s.nextInt();
        System.out.println("Enter Number 3: ");
        Integer n3 = s.nextInt();
        
        if(n1<n2 && n1<n3)
        {
            System.out.println(n1 + " is smallest");
        }
        else if(n2<n1 && n2<n3)
        {
            System.out.println(n2 + " is smallest");
        }
        else
        {
            System.out.println(n3 + " is smallest");
        }
    }
}
