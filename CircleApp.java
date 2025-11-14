/* 1). WAP to create the class name as Circle with a following methods
class Circle
{
 void setRadius(float radius)//accept the radius
 {
 }
 void showArea()
 { //write here calculation logics of circle area and display it
 }
}
public class AreaApp
{
 public static void main(String x[])
 {
 //create here object of scanner and accept the radius as input
 //create the object of area and call setRadius and pass radius input as parameter
 //call showArea() for display the display the area
 }
} */
import java.util.*;
class Circle
{
        float radius,PI=3.14f,area;
          void setRadius(float r)
          {
                radius=r; 
         
           }
 
          void showArea()
         {
              area=radius*radius*PI;
              System.out.println("Area of circle = "+area);
          }

}

public class CircleApp
{
   public static void main(String x[])
    {
       Scanner sc = new Scanner(System.in);
       Circle c = new Circle();
       System.out.println("Enter radius ");
        float radius=sc.nextFloat();
        c.setRadius(radius);
         c.showArea();
     }
}