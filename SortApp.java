//sort array
class Sort()
 {
     int [] arr;
     int size,temp;
     void setValue(int ...x)
     {
         size=x.length;
         arr = new int[size];
         {
              arr[i]=x[i];
          }
      }
     void Sort()
     {
           for(int i=0;i<size;i++)
              {
                  for(int j=i+1;j<size;j++)
                  {
                       if(arr[i]>arr[j])
                       {
                              temp = arr[i];
                              arr[i] = arr[j];
                              arr[j] = temp;
                       }
                  }
            }
      }

     void display()
     {
          System.out.println("After sorted array = ");
          for(int i=0;i<size;i++)
          {
                  System.out.println(arr[i] + "    ");
           }
           System.out.println();
     }
}
public class SortApp
{
     public static void main(String x[])
     {
         Sort obj = new Sort();
         obj.setValue(1,4,3,8,9,44,3,22,1,11);
         obj.display();
     }
}