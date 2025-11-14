/*Q1. Suppose consider we are working on billing Application and we have following types of classes 
Product with field id,name and price and it is POJO class 
Customer with field id, name address,email , contact and it is POJO class
Shop with following methods 
void storeProducts(Customer c,Product …p): this method can accept infinite product list
void calBill(): this method can calculate bill with grand total and your output should be 
*/
class Product{
private int id;
private String name;
private int quan;
private int price;
void setId(int i)
{
id=i;
}
void setName(String n)
{
name=n;
}
void setQuan(int q)
{
quan=q;
}
void setPrice(int p)
{
price=p;
}
int getId()
{
return id;
}
String getName()
{
return name;
}
int getQuan()
{
return quan;
}
int getPrice()
{
return price;
}
}
//Customer with field id, name address,email , contact and it is POJO class
class Customer{
private int cid;
private String cname;
private String cadd;
private String cemail;
private int con;
void setCId(int i)
{
cid=i;
}
void setCName(String n)
{
cname=n;
}
void setCAdd(String a)
{
cadd=a;
}
void setCEmail(String e)
{
cemail=e;
}
void setCon(int c)
{
con=c;
}
int getCId()
{
return cid;
}
String getCName()
{
return cname;
}
String getCAdd()
{
return cadd;
}
String getCEmail()
{
return  cemail;
}
int getCon()
{
return con;
}
}
/*Shop with following methods 
void storeProducts(Customer c,Product …p): this method can accept infinite product list
void calBill(): this method can calculate bill with grand total and your output should be 
*/
class Shop{
Product b1[];
Customer c1;
void storeProducts(Customer c,Product ...p)
{  
 b1=p;
 c1=c;
}
void calBill()
{ 
  System.out.println("--------------------------------------------------------------------------------");
   System.out.println("ID=" +c1.getCId()+ "  Name=" + c1.getCName() + "     Address=" + c1.getCAdd() + "  Email=" + c1.getCEmail() + "   Contact=" + c1.getCon());
  System.out.println("--------------------------------------------------------------------------------");
  System.out.print("product id\tproduct name\tproduct Quantity\tproduct prize \t total\n");
  System.out.println("--------------------------------------------------------------------------------");
  for(int i=0;i<b1.length;i++)
 {
 System.out.println(b1[i].getId()+"\t\t"+b1[i].getName()+"\t\t"+b1[i].getQuan()+"\t\t\t"+b1[i].getPrice()+"\t\t"+b1[i].getQuan()*b1[i].getPrice());
 }
 System.out.println("---------------------------------------------------------------------------------");
 int totalBill=0;
 for(int i=0;i<b1.length;i++)
 {
 totalBill=totalBill+(b1[i].getQuan()*b1[i].getPrice());
 }
 System.out.println("\t\t\t\t\tTotal Bill without GST ="+totalBill);
 double gstamt=totalBill*0.18;
 double totalamt=totalBill+gstamt;
 System.out.println("\t\t\t\t\tTotal Bill with 18% GST ="+totalamt);
}
}
public class BillApp1{
public static void main(String x[])
{
Product p=new Product();
Product p1=new Product();
Product p2=new Product();
p.setId(1);
p.setName("A");
p.setQuan(10);
p.setPrice(10);
p1.setId(2);
p1.setName("B");
p1.setQuan(20);
p1.setPrice(10);
p2.setId(2);
p2.setName("C");
p2.setQuan(100);
p2.setPrice(10);

Customer c= new Customer();
c.setCId(1);
c.setCName("sai");
c.setCAdd("pune");
c.setCEmail("sai@gmail.com");
c.setCon(223234);

Shop s=new Shop();
s.storeProducts(c,p,p1,p2);
s.calBill();
}
}