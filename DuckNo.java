//Q4. WAP to create class name as Duck with two functions 
 // void setValue(int no): this function is used for accept number as parameter 
  //void checkDuck(): this function is used for check number is duck or not 

class Duck
{
     int n;
     void setValue(int no)
      {
          n=no;
      }
    
       void checkDuck()
       {
            int temp,rem;
            temp=n;
            int flag=0;
           for(n=temp;n>0;n=n/10)
           {
                rem=n%10;
               
                if(rem==0)
                 {
                     flag=1;
                      break;
                 }
            }
            if(flag==1)
            System.out.println(temp + " is Duck number");
            else
            System.out.println(temp+ "is not duck number");
       }
}
public class DuckNo
{
     public static void main(String x[])
    {
           Duck d1 = new Duck();
           d1.setValue(102);
           d1.checkDuck();
     }
}
