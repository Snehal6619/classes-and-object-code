/*4. WAP to create the class name as Student with a following methods  
class Student 
{ void setSubMarks(int s[]) 
   { //here we need to store the array in instance variable  
   } 
   void calculatePer() 
   { //here we need to call the aggregate of six subjects marks through the array and calculate its per 
and store in instance variable. 
   }  
   void checkGrades() 
   { //here we need to check grades means per>75 && per<=100 then student in distinction  if per>60 
&& per<=75 then in first division  if per>=50 && per<=60 then second division and if per>40 && 
per<=50 then in third division and if per <40 then  student failed  
   } 
} 
public class StudentApp 
{   public static void main(String x[]) 
    { //create the object of scanner class 
     //declare the array with 6 six of type integer and store input values in array as subject marks 
//create the object of Student class and call the setSubMarks() function and pass array in it 
//then call calculatePer() student function 
//then call checkGrades() function for checking the grading of students. 
} 
} */
import java.util.*;
class Student
{
        int [] arr = new int[5];
        double percentage;
        void setSubMarks(int s[]) 
       {
              for(int i=0;i<5;i++)
              {
                  arr[i]=s[i];
               }
       }
       
        void calculatePer() 
       {
            int total=0;
            int i=0;
            while(i<5)
            {
                total=total+ arr[i];
                i++;
            }
           percentage=(total/5.0);
       }
     
       void checkGrades() 
      {
            if(percentage >75 && percentage<=100)


      }
}
public class StudentApp
{
     public static void main(Stirng x[])
     {
        Scanner sc =  new Scanner (System.in);
        Student s = new Student();
        Sytsem.out.println("   ");
        s.setSubMarks(int s[70,80,90,84,69]) ;
        s.void calculatePer();
        s.checkGrades() ;
    }
}


