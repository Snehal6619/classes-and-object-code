/* Q2. Suppose consider we are working on School Management Project and we have following classes 

Class Student  with field id ,name ,per 
Class Bus with field busid, busno,source,destination , student [] 
Bus is POjo class with methods 
void setStudent(Student …s): this method accept infinite student number 
Student [] getStudents(): this method returns an array of student classes.
Class  School with field name,address, Bus [] 
This is also POJO class with methods 
   void setBuses(Bus …b) : this method can accept infinite number of buses 
   void showBusWiseStudList(): this method can buswise student data.
Main method class or client application or driver class name as 
	SchoolingAppManagment */

class Student{
private int id;
private String name;
private int per;
void setId(int i)
{
id=i;
}
void setName(String n)
{
name=n;
}
void setPer(int p)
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
int getPer()
{
return per;
}
}
class Bus{
private int busid;
private int busno;
private String source;
private String dest;
void setBusid(int b)
{
busid=b;
}
void setBusno(int n)
{
busno=n;
}
void setSource(String s)
{
source=s;
}
void setDest(String d)
{
dest=d;
}
int getBusid(){
return busid;
}
int getBusno()
{
 return busno;
}
String getSource()
{
return source;
}
String getDest()
{
return dest;
}
//void setStudent(Student …s): this method accept infinite student number 
Student s1[];
void setStudent(Student ...s)
{
s1=s;
}

//Student [] getStudents(): this method returns an array of student classes.
public Student[] getStudents() 
{
        return s1;
}
}
/*Class  School with field name,address, Bus [] 
This is also POJO class with methods 
   void setBuses(Bus …b) : this method can accept infinite number of buses 
   void showBusWiseStudList(): this method can buswise student data.
*/
class School{
private String sname;
private String sadd;

void setSname(String sn)
{
sname=sn;
}
void setSadd(String sa)
{
sadd=sa;
}
String getSname()
{
return sname;
}
String getSadd()
{
return sadd;
}
//void setBuses(Bus …b) : this method can accept infinite number of buses 
Bus b1[];
void setBuses(Bus ...b)
{
b1=b;
}
//void showBusWiseStudList(): this method can buswise student data.
void showBusWiseStudList()
{
	System.out.println("Name ="+getSname()+" Address ="+getSadd());
	System.out.println();
	System.out.println("=============================================================================================");
   for(int i=0;i<b1.length;i++)
	{
	System.out.println("ID=" + b1[i].getBusid()+ " No=" +b1[i].getBusno()+ " Source=" + b1[i].getSource()+ " Destination=" +b1[i].getDest());
	System.out.println();
	System.out.println("------------------------------------------------------------------------------------------");
	Student[] students = b1[i].getStudents();
                 for (int j = 0; j < students.length; j++) 
	        {
                 System.out.println("ID=" + students[j].getId() + " Name=" + students[j].getName() + "  Percentage=" + students[j].getPer());
		 System.out.println(); 	
	}
	
		System.out.println("=========================================================================================");
	}
}
}
public class SchoolingAppManagment{
public static void main(String x[])
{
          // Creating Students
        Student s1 = new Student();
        s1.setId(1);
        s1.setName(" Sai ");
        s1.setPer(85);

        Student s2 = new Student();
        s2.setId(2);
        s2.setName(" Om ");
        s2.setPer(78);

        Student s3 = new Student();
        s3.setId(3);
        s3.setName(" Ram ");
        s3.setPer(90);

        Student s4 = new Student();
        s4.setId(4);
        s4.setName(" Shyam ");
        s4.setPer(88);

        // Creating Buses
        Bus b1 = new Bus();
        b1.setBusid(101);
        b1.setBusno(1);
        b1.setSource("Warje");
        b1.setDest("Pune");

        Bus b2 = new Bus();
        b2.setBusid(102);
        b2.setBusno(2);
        b2.setSource("Warje");
        b2.setDest("Baner");

        // Assigning students to buses
        b1.setStudent(s1, s2);
        b2.setStudent(s3, s4);

        // Creating School
        School school = new School();
        school.setSname(" GTH tech hub");
        school.setSadd(" Warje ");
        school.setBuses(b1, b2);

        // Display bus-wise student list
        school.showBusWiseStudList();

}
}