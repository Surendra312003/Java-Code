class Revenue {
    int sum;
    int add;

    public Revenue() {
        System.out.println("this is construnctor");

    }

    void chai() {
        sum+=1;
    }

    void rev()
    {
       System.out.println( "Revenue:"+(sum+add));
    }

    void display() {
        System.out.println(sum + add);
        rev();
    }
}
public class Rent {
    public static void main(String args[]) {
        Revenue obj = new Revenue();
        obj.sum = 5;
        obj.add = 10;
        obj.display();
        obj.chai();
        obj.display();
        obj.chai();
        
        // obj.rev();
       

        
    }
    
}
