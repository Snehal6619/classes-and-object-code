//reversed array using function

class Rev
{
       int a,temp;
       void setValue(int ...x)
       {
           a=Arrays.copyOf(x, x.length);
        }
        void rev ()
        {
           for(i=0,j=a.length-1;i<=j;i++,j--)
            {
               temp=a[i];
                a[i]=a[j];
                a[j]=temp;
            }
           System.out.println("Reverse array"+a[i]);
      }
}
 public class RevArray
{
     public static void main(String x[])
    {
         Rev r1 = new Rev();
         r1.setValue(10,30,40,50,20);
         r1.rev();
     }
}
  
           