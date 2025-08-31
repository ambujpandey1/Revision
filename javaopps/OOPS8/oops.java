package OOPS8;
// method overriding

// runtime polymorphism

class Animal {
  void walk() {
    System.out.println("Animal walks");
  }
}

class Horse extends Animal {
  @Override
  void walk() {
    System.out.println("Horse walks on 4 legs");
  }
}

class Chicken extends Animal {
  @Override
  void walk() {
    System.out.println("Chicken walks on 2 legs");
  }
}

public class oops {
  public static void main(String[] args) {
    Animal a;
    a = new Horse();
    a.walk();
    a = new Chicken();
    a.walk();
  }
}
