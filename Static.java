class nonaccessmodifiers {
    static String name = "surendra";

    static void show() {
        System.out.println(name);
    }
}
public class Static {

    public static void main(String[] args) {

        nonaccessmodifiers.show();

        // nonaccessmodifiers obj = new nonaccessmodifiers();
        // obj.show();
    //    System.out.println(nonaccessmodifiers.name); 
        
    }
    
}
