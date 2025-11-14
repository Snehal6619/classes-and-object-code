// WAP to create class name as Factorial with function
import java.util.*;
class Factorial
{
     int fact,i,n;
     void setNum()
     {
           Scanner sc = new Scanner (System.in);
            System.out.println("Enetr number");
            n=sc.nextInt();
      }
      void showFactorial()
      {
           fact=1;
           i=1;
           while(i<=n)
           {
                  fact=fact*i;
                   i++;
            }
        System.out.println("Factorial = " + fact);
      }
}
public class FactApp
{
     public static void main(String x[])
     {
          Factorial fact = new Factorial();
          fact.setNum();
          fact.showFactorial();
     }
}