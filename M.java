public class M
{
int sum(int a, int b)
{
return a+b;
}
int sum(int a,int b,int c)
{
return a+b+c;
}
public static void main(String args[])
{
M ob1=new M();
System.out.println(ob1.sum(5,6));
System.out.println(ob1.sum(5,6,1));
}
}
