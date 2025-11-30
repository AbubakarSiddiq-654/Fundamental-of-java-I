import java.util.Scanner;
public class pay
{
  public static void main(String[]args)
{
    Scanner keyboard=new Scanner (System.in);
    double hours;
    double rate;
    double pay;
    System.out.println("how many hours did you work");
    hours=keyboard.nextDouble();
    System.out.println("how much did you get paid");
    rate=keyboard.nextDouble();
    if (hours<=40)
       pay=hours * rate;
    else
       pay=(hours-40) * (1.5 * rate) + 40 * rate;
   	 System.out.println("you earned $" + pay);
}
}