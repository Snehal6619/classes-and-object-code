//Studen application
class Student
{
     private int  id;
     private String name;
     private float per;
     void setId(int i)
     {
         id=i;
      }
    void setName(String n)
    {
        name=n;
     }
    void setPer(float p)
    {
         per=p;
    }
    int getId()
    {
          return id;
     }
    String getName()
    {
          return name;
    }
    float getPer()
   {
          return per;
    }
}
 class ClassRoom
{
      Student stud[];
      void  addStudents(Student ...s)
     {
        stud=s;      
     }

     void showStudent()
     {
          for(int i=0;i<stud.length;i++)
          {
                  System.out.println(stud[i].getId()+"\t"+ stud[i].getName()+"\t"+stud[i].getPer());
          }
     }
}
public class StudApp
{
      public static void main(String x[])
      {
            Student s1= new Student ();
            s1.setId(1);
            s1.setName("ABC");
            s1.setPer(80.5f);

            Student s2= new Student ();
            s2.setId(2);
            s2.setName("ABC");
            s2.setPer(90.5f);

            Student s3= new Student ();
            s3.setId(1);
            s3.setName("ABC");
            s3.setPer(85.5f);
       
            ClassRoom cr = new ClassRoom(); 
             cr.addStudents(s1,s2,s3);
              cr.showStudent();

      }
}

