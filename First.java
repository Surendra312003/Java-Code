import java.util.*;

class Pen {
  String color;
  String type;

  public void write() {
    System.out.println("Write Something");
  }
   // Normal Constructo!
  Pen() {
    System.out.println("Constructer called.");
  }
  // Pen(String color, String type) {
  //   this.color = color;
  //   this.type = type;
  // }
}

class First {
  public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     Pen pen1 = new Pen();
     // pen1.color = sc.next(); 
     pen1.write();
  }
}
