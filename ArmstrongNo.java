//Q2. WAP to create class name Armstrong with two methods 
//void setNum(int no): this function can accept number as parameter 
//void checkArm(): this function can check number is armstrong or not 
import java.util.*;
class Armstrong
{
     int n;
      void setNum(int no)
       {
            n=no;
        }
       void checkArm()
       {
               int temp,digit,rem,sum,p,i;
               temp=n;
               digit=0;
               while(n!=0)
               {
                    n=n/10;
                    digit++;
               }
               System.out.println(" Digit" + digit);
               n=temp;
               sum=0;
               while(n!=0)
                {
                       rem=n%10;
                       p=1;
                       i=1;
                       while(i<=digit)
                       {
                          p=p*rem;
                          i++;
                      }
                     sum=sum+p;
                     n=n/10;
                }
                if(sum==temp)
               System.out.println(temp+ " is Armstrong number");
               else
               System.out.println(temp+ " is not  Armstrong number");
      }
}
public class ArmstrongNo
{
      public static void main(String x[])
     {
            Armstrong a1 = new Armstrong();
            a1.setNum(153);
            a1.checkArm();
     }
}
             
