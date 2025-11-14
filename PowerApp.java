// WAP to create class name as Power with function
import java.util.*;
class Power
{
    int index,base,power;
    void setNum()
    {
          Scanner sc = new Scanner(System.in);
          System.out.println("Enter base value");
          base=sc.nextInt();
          System.out.println("Enter index value");
          index=sc.nextInt();
     }
     void showPower()
     {
           power=1;
           int count=0;
           while(count<index)
           {
                power=power*base;
                count++;
           }
         System.out.println("Power = " + power);
      }
 }
  public class PowerApp
  {
           public static void main(String x[])
          {
               Power p = new Power();
               p.setNum();
               p.showPower();
          }
  }