package OOPS1;

// Source code is decompiled from a .class file using FernFlower decompiler.
class pen {
  String name;
  String color;
  int price;

  public void write() {
    System.out.println("Writing something");
  }

  public void printColor() {
    System.out.println(this.color);
  }

}

// class Student {
// String name;
// int age;

// public void printInfo() {
// System.out.println(this.name);
// System.out.println(this.age);
// }

// // Non Parametrised Constructer
// // Student() {
// // System.out.println("Constructor called");
// // }

// // Parametrised Constructer
// // Student(String name, int age) {
// // this.name = name;
// // this.age = age;

// // }

// // Copy Constructer
// Student(Student s2) {
// this.name = s2.name;
// this.age = s2.age;

// }

// // Default Constructer
// Student() {
// }
// }

class Student {
  String name;
  int age;

  public void printInfo(String name) {
    System.out.println(name);
  }

  public void printInfo(int age) {
    System.out.println(age);
  }

  public void printInfo(String name, int age) {
    System.out.println(name + " " + age);
  }
}

public class oops1 {
  static int count;

  public static void main(String[] args) {
    // COmpile time polymorphism or method overloading
    Student s1 = new Student();
    s1.name = "John";
    s1.age = 22;
    s1.printInfo(s1.name);
    s1.printInfo(s1.age);
    s1.printInfo(s1.name, s1.age);

    // Student s1 = new Student();
    // s1.name = "John";
    // s1.age = 22;
    // Student s2 = new Student(s1);
    // // s1.printInfo();
    // s2.printInfo();

    // pen p1 = new pen();
    // p1.name = "cello";
    // p1.color = "blue";
    // p1.price = 10;

    // pen p2 = new pen();
    // p2.name = "reynolds";
    // p2.color = "black";
    // p2.price = 15;

    // System.out.println(p1.name);
    // System.out.println(p1.color);
    // System.out.println(p1.price);

    // System.out.println(p2.name);
    // System.out.println(p2.color);
    // System.out.println(p2.price);

    // count = 2;
    // System.out.println(count);

    // p1.write();
    // p2.printColor();
  }
}