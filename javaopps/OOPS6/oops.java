package OOPS6;

// Multiple Inheritance using interface
interface Animal {

  void walk();
}

interface Hervibore {
  void eatGrass();
}

class Horse implements Animal, Hervibore {
  public void walk() {
    System.out.println("Horse walks on 4 legs");
  }

  public void eatGrass() {
    System.out.println("Horse eats grass");
  }

}

public class oops {
  public static void main(String[] args) {
    Horse horse = new Horse();
    horse.walk();
    horse.eatGrass();
  }
}
