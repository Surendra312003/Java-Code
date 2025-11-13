import Owner.Me;

class Others extends Me {
     protected String OthersName = "Bhai";
}
public class MyClass {
    public static void main(String[] args) {
        Others obj = new Others();

        System.out.println(obj.Name);
         System.out.println(obj.OthersName);
    }
    
}
