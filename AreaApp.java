/* 2.Create the Class Name as Rectangle with a following methods and write its logics.
class Rectangle
{ void setLengthWidth(int len,int wid)//accept the radius
 {
 }
 void showArea()
 { //write here calculation logics of circle area and display it
 }
}
public class AreaApp
{ public static void main(String x[])
 { //create here object of scanner and accept the length and width as input
 //create the object of Rectangle and call setLengthWidth and pass radius input as parameter
 //call showArea() for display the display the area
 }
} */

import java.util.*;
class Ractangle
{
     int length,width,area;
     void setLengthWidth(int l, int w)
     {
           length=l;
           width=w;
      }
     
      void showArea()
      {
          area=length*width;
          System.out.println("Area of ractangle = " + area);
      }
}

public class AreaApp
{
     public static void main(String x[])
     {
        Scanner sc= new Scanner (System.in);
        Ractangle r = new Ractangle();
        System.out.println("Enetr a length of ractangle");
        int length=sc.nextInt();
        System.out.println("Enetr a width of ractangle");
        int width = sc.nextInt();
        
         r.setLengthWidth(length,width);
         r.showArea();
      }
}