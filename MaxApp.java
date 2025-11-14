/*print maximum element in array */
class  FindMax
{
    int m;   // class variable program madhi kuth pn accaess karata yeil to aaplyala
    void setValue(int ...x)  // atomatic x size cha array tyani tayar kela khali jya value deu array madhi tya yetil
    {
       int max=x[0];              // logic maximum array find karanyach
       for(int i=1;i<x.length;i++)
        {
            if(max<x[i])   //1<2T   2<3T   3<4T  4<5T   5<6F
            max=x[i];      //2          3          4        5
        }
        m=max;         // jr appan array return kela tr to aaplyala baher access honar nahi mhanun to m varriable madhi store krun ghetala
    }
    int getMax ()     //function
    {
       return m;        // array madhi maximum value return keli 
     }
}
public class MaxApp
{
    public static void main(String x[])
    {
        FindMax f = new FindMax();    // object create kela
        f.setValue(1,2,3,4,5);               // refence value ni array medhi value pass kelya
        int result=f.getMax();                   
        System.out.println(" Maximum array element = " + result);  // maximum value print karel to array madhali 5
   }
}