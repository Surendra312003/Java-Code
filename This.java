class villan {
    String name;
    int age;

    public villan(String name) {
        this.name = name;
        System.out.println(name); // this key acces class variables other it will gives null
        System.out.println(this.name);

        
    }
}
public class This {
    public static void main(String[] args) {
        villan obj = new villan("venom");
       
        
    }
    
}
