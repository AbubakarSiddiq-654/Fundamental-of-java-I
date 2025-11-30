import java.util.*;
public class SalesTax {
   public static void main(String[]args) {

       double final_TAX_RATE=0.05;
       double price;
       double tax;
       double total;
       String item;

       Scanner sc=new Scanner(System.in);

       System.out.print("item description:  ");
       item = sc.next();
       System.out.print("item price : $");
       price =sc.nextDouble();
       tax =price +  final_TAX_RATE;
       total =price * tax;

       System.out.print(item +"   $");
       System.out.println(price);
       System.out.print("Tax   $");
       System.out.println(tax);
       System.out.print("Total    $");
       System.out.println(total);
       }
}