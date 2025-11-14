//find max number in array
class Max
{
      int m;
      void setValue(int ...x)
      {
          // m=x;
           int max=x[0];
           for(int i=0;i<x.length;i++)
           {
                 if(max<x[i])
                     max=x[i];
            }
          m=max;
       }
       int getMax()
       {
           return m;
      }
}
public class MaxNumArray
{
     public static void main(String x[])   
     {
           Max m=new Max();
           m.setValue(10,20,30,40,50);
           int res=m.getMax();
           System.out.println("Max element in array" + res );
     }
}
/*class Max
{
    int m;
    void setValue(int ...x)
    {
         int max=x[0];
         for(i=0;i<x.length;i++)
         {
               if(max<x[i])
               max=x[i];
          }
         m=max;
     }
     int getMax()
      {
          return m;
       }
}
public class MaxApp
{  
    public static void main(String x[])
    {
         Max m=new Max();
         m.setValue(10,20,30,40,50);
         int res=m.getValue();
         System.out.println(res);
     }
}*/

class Max
{
    int m;
    void setValue{int ...x)
     {
           int max=x[0];
           for(int i=0;i<x.length;i++)
           {
                  if(max<x[i])
                      max=x[i];
            }
           m=max;
     }
     int getMax()
     {
        return max;  
       }
}
public class MaxApp
{
     public static void main(String x[])
     {
          max m=new max();
          m.setValue(10,20,30,40,50);
           int res=m.getValue();
          System.out.println(res);
     }
}


