package OOPS5;

// Abstract class and Abstract method
abstract class Animal {
  abstract void Walk();

  Animal() {
    System.out.println("Animal Constructor called");
  }
}

class Horse extends Animal {
  Horse() {
    System.out.println("Horse Constructor called");
  }

  public void Walk() {
    System.out.println("Horse Walks on 4 legs");
  }
}

class Chicken extends Animal {
  public void Walk() {
    System.out.println("Chicken Walks on 2 legs");
  }
}

public class oops {
  public static void main(String[] args) {
    Horse horse = new Horse();
    horse.Walk();
    Chicken chicken = new Chicken();
    chicken.Walk();

    // Animmal a = new Animal(); // This will throw error as we cannot create object
    // of abstract class
  }
}
