class Og {
    String Name = "Orginial Gangster";
    int timeline = 1980;

    void action() {
        System.out.println(2);
    }

    
}

class Omi extends Og {
    String Name = "Omi bhau";
    int age = 35;
    @Override
     void action() {
        System.out.println(1);
    }
}
public class Overriding {

    public static void main(String[] args) {
        Omi obj = new Omi();
        obj.action();
        
     
    }
    
}
