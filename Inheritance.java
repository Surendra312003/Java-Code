class Owner {
    String ownerName = "AbhiNav";
    int ownerAge = 6;

    void boom() {
        System.out.println("owner class");
    }
}
class Humans extends Owner{
    String Name;
    int Age;

    public Humans(String Name, int Age) {
        this.Name = Name;
        this.Age = Age;

    }

    void show() {
        System.out.println(Name + " " + Age);
    }
}
class Company extends Owner {
    String Name;
    int Salary;

    public Company(String Name, int Salary) {
        this.Name = Name;
        this.Salary=Salary;
        
    }

    void display() {
        System.out.println(Name+" "+Salary);
    }
}
public class Inheritance {

    public static void main(String[] args) {
        Humans obj = new Humans("suri", 22);
        obj.show();
        Company obj1 = new Company("Tcs", 100000);
        obj1.display();
        obj1.boom();
        
    }
}