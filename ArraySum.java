//variable argument
/*class App
{
    int arr[];
     void  setValue(int ...x)
     {
          arr=x;
     }
     void display()
    {
         for(int i=0;i<arr.length;i++)
            {
                 System.out.println( arr[i]);
            }
     }
}
public class App1
{
    public static void main(String x[])
    {
        App a1 = new App();
        a1.setValue(10 ,20 ,30 ,40 ,50);
        a1.display();
     }
}*/

// sum of array
/*class Sum
{
     int arr[];
     void setValue(int ...x)
     {
         arr=x;
      }
      void display()
     {
          int i,sum=0;
         for( i=0;i<arr.length;i++)
         {
              sum=sum+arr[i];
          }
         System.out.println( "Sum of array = "+sum);
     }
}
public class ArraySum
{
       public static void main(String x[])  
      {
            Sum s = new Sum();
            s.setValue(10, 20, 30, 40, 50);
            s.display();
       }
}*/

//wap to display only even element of array
class Even
{
     int arr[];
     void setValue(int ...x)
     {
         arr=x;
     }
     void display()
     {
            System.out.println("Print even number");
             for(int i=0;i<arr.length.i++)   
             {
                  if(i%2==0)
                  {  
                       System.out.println(arr[i]);
                   }
              }  
     } 
}
public class EvenApp
{
     public static void main(String x[])
     {
            Even e1 = new Even();
            e1.setValue(1, 2, 3, 4, 5);
            e1.display();
      }
}