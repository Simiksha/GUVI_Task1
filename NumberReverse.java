package GUVI_Task1;

import java.util.Scanner;
public class NumberReverse {
    public static void main(String[] args) {
        
        Scanner s = new Scanner(System.in);
        
        System.out.println("Enter a number: ");
        int num = s.nextInt();
        
        System.out.println("Original Number: " + num);
        
        int revNum = 0;
        
        while(num > 0){
            int lastDigit = num % 10;
            revNum = (revNum + lastDigit) * 10;
            num = num/10;
            //System.out.println("Last Digit: " + lastDigit + ", Num: " + num + ", RevNum : " +revNum);
        }
        
        revNum = revNum / 10;
        
        System.out.println("Reversed Number: " + revNum);
    }
}