//creat employee App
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
class Company
{
     Employee emp[];
     void addNewEmployee(Employee ...e)
     {
          emp=e;
     }

      void showEmployee()
     {
         for(int i=0;i<emp.length;i++)
        {
           
          System.out.println(" Id " + emp[i].getId()+ " Name " + emp[i].getName() + " Salary " + emp[i].getSal());
       }
    }
}
public class Employee2App
{
    public static void main(String x[])
    {
              
        Employee e=new Employee();
        e.setId(1);
        e.setName("ABC");
        e.setSal(10000);

        Employee e1=new Employee();
        e1.setId(2);
        e1.setName("PQR");
        e1.setSal(12000);
     
       Employee e2=new Employee();
        e2.setId(2);
        e2.setName("XYZ");
        e2.setSal(15000);

         Company c= new Company();
        c.addNewEmployee( e,e1,e2);
        c.showEmployee();


    }
}