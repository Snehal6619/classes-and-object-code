class Value
{
     int a[ ];
     void setValue(int a1[])
     {
             a=a1;
            a[1]=100;
     }
     void dis()
     {
          System.out.println("Value of array from child class");
          for(int i=0;i<a.length;i++)
          {
                System.out.println(a[i]);
          }
     }
}
public class CallByRef
{
   public static void main(String x[])
    {
      int arr[]={10,20,30,40,50};
      Value v= new Value();
      v.setValue(arr);
      v.dis();
      System.out.println("value of array from parent class");
      for(int i=0;i<arr.length;i++)
      {
               System.out.println(arr[i]);
       }
   }
}