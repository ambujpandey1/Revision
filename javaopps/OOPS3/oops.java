// Inheritance
/*
A class can inherit properties and methods from another class
The class which inherits is called subclass or child class
The class from which the properties and methods are inherited is called superclass or parent class
The keyword used for inheritance is 'extends'
Example: class A extends B


Types:
1. Single Inheritance: A class inherits from one superclass
2. Multilevel Inheritance: A class inherits from a superclass which itself inherits from another superclass
3. Hierarchical Inheritance: Multiple classes inherit from a single superclass
4. Multiple Inheritance (Not supported in Java): A class inherits from multiple superclasses (can be achieved using interfaces)
5. Hybrid Inheritance (Not supported in Java): A combination of two or more types of inheritance (can be achieved using interfaces)

 */
class Shape {
  String color;
}

class Triangle extends Shape {
  int height;
  int base;

  public void color() {
    System.out.println(color);
  }

  class Circle extends Shape {
    public void area(int r) {
      System.out.println(3.14 * r * r);
    }
  }

  public void area() {
    System.out.println(color);
    System.out.println(0.5 * height * base);
  }
}

class equilateralTriangle extends Triangle {

  public void area(int l, int b) {
    System.out.println(0.5 * l * b);
  }

}

public class oops {

  public static void main(String[] args) {
    Triangle t1 = new Triangle();
    t1.color = "Red";
    t1.height = 5;
    t1.base = 4;
    t1.area();

    equilateralTriangle et1 = new equilateralTriangle();
    et1.color = "Blue";
    et1.area(5, 4);
    et1.color();
  }
}
