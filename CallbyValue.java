class sample
{
    void add(int a,int b)
    {
        System.out.println("beforevalues:"+a+","+b);
        System.out.println("add:"+(a+b));
        a=10;
        b=20;
        System.out.println("a,b values:"+a+","+b);
    }
}
public class CallbyValue {
    public static void main(String[] args) {
        int p=15;
        int q=20;
        System.out.println("before p,q:"+p+","+q);
        sample s=new sample();
        s.add(p,q);
        System.out.println("after p,q values:"+p+","+q);
        System.out.println("This is call by value ");

    }
    
}
