class Vadapov {
    String name = "veonm";

    class thikka {
        String Name = "surendra";
    }
}
public class Innerclass {
    public static void main(String[] args) {
        Vadapov br = new Vadapov();
        System.out.println(br.name);
        Vadapov.thikka th = br.new thikka();
        System.out.println(th.Name);
        
    }
    
}
