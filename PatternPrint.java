package GUVI_Task1;

public class PatternPrint {
    public static void main(String[] args) {
        
        for(int i=1; i<=5; i++)
        {
            for(int j=1; j<=5; j++)
            {
                if(j<=i)
                {
                    System.out.print(6 - j + " ");
                }
                else
                {
                    System.out.print(6 - i + " ");
                    
                }
                
            }
            System.out.println("");
        }
        
    }
}
