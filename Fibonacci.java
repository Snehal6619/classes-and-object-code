 //Q5. WAP to create class name as Fibo with two functions 
//void setLimit(int limit): this function is used for set the limit for fibonacci series 
//void checkFibo(): this function can print the fibonacci series 

class Fibonacci
{
     int n;
     void setLimit(int limit)
     {
         n=limit;
      }

     void checkFibo()
     {
          int a = 0, b=1,c,count=0;
          while(count<=10)
         {
               System.out.println("    " + a);
               c= a+b;
                a=b;
                b=c;
               count++;
         }
     }
}

public class Fibonacci
{
    public static void main(String x[])
    {
         Fibonacci f1 = new  Fibonacci();
         f1.setLimit(10);
         f2.checkFibo();
     }
}
   
