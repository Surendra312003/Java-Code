class Example {
    public String Name;
    private int age;

    private void show(int a) {
        this.age = a;
        System.out.println(Name);
        System.out.println(age);
    }

    void at() {
        show(5);
    }
}

public class AccessModifires {
    public static void main(String[] args) {
        Example obj = new Example();
        obj.Name = "suri";
        System.out.println(obj.Name);
        obj.at();
        
        System.out.println(age);

        // in this code i have called private mehtod inside the class --> (obj.at();) here called 
        
    }
    
}
