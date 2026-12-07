
import java.util.Scanner;

public class ShoppingCart1 {
public static void main(String[] args)
{
    Scanner sc= new Scanner(System.in);
    double subtotal = 0;

    for (int i=1; i<=5; i++)
    {
        System.out.println("Enter the product price : " + i);
        double product = sc.nextDouble();
        System.out.println("Enter the Quantity : " + i);
        int Qty = sc.nextInt();

        subtotal =subtotal + (product * Qty );
    }
     

     double GST = subtotal + (subtotal * 18/100);

     double discount = 0;
    
     if(subtotal >=3000)
     {
        discount = subtotal - (subtotal * 5 /100);
     }
     else
     {
        System.out.println("The total Bill is : " + subtotal);
     }
   
    
}
}