//rev array
/*class Rev 
{
      int arr[];
      int size;
      void setValue(int ...x)
     {
          size=x.length;
          arr=new int[size];
          for(int i=0;i<size;i++)
          {
                 arr[i]=x[i];
           }
      }
     void rev()
     {
           System.out.println("before revrse array");
            for(int i=0;i<size;i++)
             {
                  System.out.println(arr[i]);
             }
            int temp;
            for(int i=0,j=size-1;i<=j;i++,j--)
            {
                 temp=arr[i];
                  arr[i]=arr[j];
                  arr[j]=temp;
             }
           System.out.println("After revrse  array");
           for(int i=0;i<size;i++)
           {
                System.out.println(arr[i]);
           }
     }
}
public class Rev1App
{
     public static void main(String x[])
    {
      Rev r = new Rev();
      r.setValue(10,20,30,40,50);
      r.rev();
      
    }
}

class Rev
{
      int arr[];
      int size;
      void setValue(int...x);
      {
            size=x.length;
            arr=new int[size];
            {
                  arr[i]=x[i];
            }
      }
      void getMax()
     {
          System.out.println("Befor sorting array");
          for(int i=0;i<size;i++)
          {
                System.out.println(arr[i]);
          }
         int temp;
         for(int i=0,j=size-1;i<=j;i++,j--)
         {
                temp=arr[i];
                arra[i]=arr[j];
                arr[j]=temp;
          }
         System.out.println("After sorting array");
         for(int i=0;i<size;i++)
          {
                 System.out.println(arr[i]);
          }
      }
}*/