//variable argument
class App
{
    int arr[];
     void  setValue(int ...x)
     {
          arr=x;
     }
     void display()
    {
         for(i=0;i<arr.length;i++)
            {
                 System.out.println("Array " + arr[i]);
            }
     }
}
public class App1
{
    public static void main(String x[])
    {
        App a1 = new App();
        a1.setValue(10 20 30 40 50);
        a1.display();
     }
}