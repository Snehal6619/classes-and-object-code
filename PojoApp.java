//POJO class Example
class Employee
{
       private int id;
       private String name;
       private int sal;
      void setId(int i)
      {
          id=i;
      }
      void setName(String n)
      {
            name=n;
       }
      void setSal(int s)
     {
            sal=s;
      }
      int getId()
      {
            return id;
       }
      String getName()
      {
                return name;
       }
       int getSal()
       {
              return sal;
        }
}
public class PojoApp
{
    public static void main(String x[])
   {
         Employee emp=new Employee();
         emp.setId(1);
         emp.setName("ABC");
         emp.setSal(10000);
         int empid=emp.getId();
         String empname=emp.getName();
         int empsal=emp.getSal();
         System.out.println("Employee id = " +empid);
         System.out.println("Employee name = " +empname);
         System.out.println("Employee salary  = "+empsal);
     }
}