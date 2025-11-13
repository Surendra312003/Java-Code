// mulitiple inheritance will possible with interfaces
// only one class inherits one class
// all variables must be intialized
interface Old {
    String Name = "surendra";

    void show();


}

interface Young {
    String name = "venom";

}

class chaipodiSupplier implements Old, Young {
    public void show() {
        System.out.println("im from Old interface");
    }
   
    
}
public class MulitipleInheritance {
    public static void main(String[] args) {
        chaipodiSupplier obj = new chaipodiSupplier();
        System.out.println(obj.Name);
        System.out.println(obj.name);
        obj.show();
    }
    
}
