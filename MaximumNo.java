//find max function with function calling
class FindMax
{
     int max,i;
     void setValue(int ...x)
     {
         
        max=x[0];
        for(i=1;i<x.length;i++)
        {
             if(max<x[i])
             max=x[i];
         }

      }
      int getMax()
      {
          return max;
       }
}
public class MaximumNo
{
     public static void main(String x[])
     {
         FindMax m1 = new FindMax();
         m1.setValue(10,20,30,40,50);
          int result=  m1.getMax();
          System.out.println("maximum array element = " + result);

      }
}
