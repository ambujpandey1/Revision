package OOPS7;

// Static keyword in java
// static variable, static method, static block, static class
// static variable: A variable which is common to all the objects of the class
// static method: A method which can be called without creating object of the class
// static block: A block which is executed before the main method
class Student {
  static String SchName;
  String stuName;
}

public class oops {
  public static void main(String[] args) {
    Student.SchName = "ABC School";
    Student s1 = new Student();
    s1.stuName = "John";
    System.out.println(s1.stuName);
    System.out.println(s1.SchName);
    Student s2 = new Student();
    s2.stuName = "Doe";
    System.out.println(s2.stuName);
  }
}
