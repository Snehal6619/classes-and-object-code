//sort the array using function

class Sort
{
      int i,j,temp,size;
      int [] arr;
      void setValue(int ...x)
      {
           size=x.length;
           arr  = new int [size];
           for(i=0;i<size;i++)
           {
                arr[i]=x[i];
           }
        }
       void sort()
       {
           for(i=0;i<size-1;i++)
            {
                 for(j=i+1;j<size-i-1;j++)
                 {
                     if(arr[i]>arr[j])
                     {
                        temp=arr[i];
                        arr[i]=arr[j];
                        arr[j]=temp;
                     }
                  }
            }
        }
        void display()
        {
              System.out.println(" sorted matrix  " + arr[i]);
         }
 }
public class SortArray
{
     public static void main(String x[])
     {
           Sort s1 = new Sort();
           s1.setValue(50,20,10,40,30);
           s1.display();
           
      }
}

        
