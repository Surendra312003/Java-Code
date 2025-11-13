class Hero {
    String name;
    int age;

    // Constructor//
    public Hero(String n, int a) {
        name = n;
        age = a;
        System.out.println("this constructor class");
        System.out.println(name + " " + age);

    }

    void display() {
        System.out.println(name+" "+age);
    }

}
public class Constructors {
    public static void main(String[] args) {
        Hero obj = new Hero("suri", 22);
        obj.display();
        Hero obj1 = new Hero("abhi", 6);
        obj1.display();
        
    }
    
}
