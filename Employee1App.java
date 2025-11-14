/*class Employee
{
   int id;
   String name;
   String address;
   void setValue(int i,String n,String a)
   {
        id=i;
        name=n;
        address=a;
    } 
   
    void display()
    {
         System.out.println(" id = " +   id   +    " name = " +   name  +     "address = "   +    address);     
    
    }
}
public class Employee1App
{
   public static void main(String x[])

    {
          Employee obj=new Employee();
          obj.setValue(1 ," Sai "  ,"Pune");
          obj.display();
    }
}*/

//wap to print sum of two number
import java.util.*;
 class Add
{
    int a;
    int b;
    void setValue(int n1,int n2)
    {
          a=n1;    
          b=n2;
     }
    
     void display()
     {
           System.out.println("Sum of two number " + (a+b));
     }
} 
public class AddApp
{
      public static void main(String x[])
     {
         Scanner sc = new Scanner (System.in);
         System.out.println("Enter two number" );
         int n1=sc.nextInt();
         int n2=sc.nextInt();
         
         Add a1= new Add();
         a1.setValue(5,3);
         a1.display();
     }
}

