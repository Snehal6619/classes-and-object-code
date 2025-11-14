//*Q1. WAP to create class name as Perfect with two methods 
//void setNum(int no): this function can accept number as parameter 
//void findPerfect(): this function can check number is perfect or not 

import java.util.*;
class Perfect
{
      int n;
      void setNum(int no)
      {
          n=no;
       }
      void findPerfect()
      {
           int i=1;
           int sum=0;
            while(i<n)
            {
                 if(n%i==0)
                 {
                     sum=sum+i;
                  }
                  i++;
            }
                 if(sum==n)
                System.out.println(n+" is perfect number");
                else
                System.out.println(n+" is not perfect number");
            
      }
}
public class PerfectNo
{
       public static void main(String x[])
       {
              Perfect p1 = new Perfect();
              p1.setNum(6);
              p1.findPerfect();
       }
}


