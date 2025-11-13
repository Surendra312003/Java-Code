abstract class Parent {
     String Name = "suri";

    abstract void show();

    void display() {
        System.out.println("im from abstract class");
    }
}

class Children extends Parent {
    @Override
    void show() {
        System.out.println("im child came from parent");
    }
    
}
public class Abstract {
    public static void main(String[] args) {
        Children obj = new Children();
        obj.display();
        obj.show();


        
    }
    
}
