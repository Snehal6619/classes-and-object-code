import java.util.*;
class Value
{
     int val;
     void setValue(int n)
     {
              val=n;
              val=100;
     }    
     void display()
      {
             System.out.println("the value from value"+val);
       }  
}
public class CallByVal
{
    public static void main(String x[])
   { 
     Value v1=new Value();
     int n=10;
     v1.setValue(n);
     v1.display();
     System.out.println("the value from main method="+n);
   }
}