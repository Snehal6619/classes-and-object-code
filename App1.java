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
class Sum
{
     int arr[];
     void setValue(int ...x)
     {
         arr=x;
      }
      void display()
     {
          int sum=0;
         for(int i=0;i<arr.length;i++)
         {
              sum=sum+arr[i];
          }
         System.out.println(arr[i]+ "Sum of array"+sum);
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
}