// WAP to create class name as Reverse with function
import java.util.*;
class Reverse
{
     int rev,n;
     void setValue()
     {
          Scanner sc = new Scanner (System.in);
          System.out.println("Enetr a number ");
          n=sc.nextInt();
      }
      void showRev()
     {
           rev= (n%10)*100  + (  (n/10)%10  ) *10 + n/100;
           System.out.println(" Reverse number " + rev);
      }
 }
public class RevApp
{
     public static void main(String x[])
     {
          Reverse rev = new Reverse();
          rev.setValue();
          rev.showRev();
    }
}