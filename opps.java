
class Human {
    String name;  // instance variables 
    int age;

    public void speak() { // instance methods
        System.out.println("hllo my name is:"+name);
    }

}

    public class opps {
    

    public static void main(String[] args) {
        Human obj = new Human();
        obj.name = "suri";
        System.out.println(obj.name);
        obj.speak();
        
    }
    
}
