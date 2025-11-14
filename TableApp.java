//creat table with function classes and object
import java.util.*;
 class  Table
{
     int i,n;
     void setValue()
     {
           Scanner sc = new Scanner(System.in);
           System.out.println("enter value");
           n=sc.nextInt();
      }
     void showTable()
     {
          for(i=1;i<=10;i++)
          System.out.println(n + " *  " + i + " = " + (n*i));
      }
  }
 public class TableApp
{
       public static void main(String x[])
       {
           Table table=new Table();
           table.setValue();
           table.showTable();
       }
} 
     
          