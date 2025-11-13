class metho{
    int a=2;
    int b=4;
    void add()
    {
        System.out.println(+(a+b));
    }
    void add(int p)
    {
        System.out.println(p+5);

    }
    void add(int p,int q)
    {
        System.out.println(+(p+q));
    }
    void add(float r,float s)
    {
        System.out.println(+(r+s));
    }
    void add(double t,double u)
    {
        System.out.println(+(t+u));
    }
}

public class Overloading 
{
    public static void main(String[] args) 
    {
        metho obj=new metho();
        obj.add();
        obj.add(7);
        obj.add(4,7);
        obj.add(2.5f,4.8f);
        obj.add(1.4,5.7);
        System.out.println("this is method overloading");
    }
    
}
