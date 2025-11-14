//Q3. WAP to create class name as Prime with two functions 
//void setValue(int no): this function is used for accept number as parameter 
//void checkPrime(): this function can check number is prime or not

class Prime
{
    int n;
    void setValue(int no)
     {
           n=no;
      }
      void checkPrime()
      {
            int count=0;
            for(int i=1;i<=n;i++)
           {
               if(n%i==0)
                {
                   count++;
                 }
            }
              if(count==2)
              System.out.println(n + " is prime number");
              else
              System.out.println( n + " is not prime number");
      }
}
public class PrimeNo
{
      public static void main(String x[])
     {
              Prime p1 = new Prime();
              p1.setValue(5);
              p1.checkPrime();
      }
}
