class Employee
{
   int id;
   String name;
   String address;
   void setVlaue(int i,String n,String a)
   {
        id=i;
        name=n;
        address=a;
    } 
   
    void display()
    {
         System.out.println(" id = " +id + "name="+name+ "address"+address);     
    
    }
}
public class Employee1App
{
   public static void main(String x[])

    {
          Employee emp=new Employee();
          emp.setValue(1 ,"Sai","Pune");
          emp.display();
    }
}

