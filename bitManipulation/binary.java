import java.util.Scanner;

public class binary {
  public static void main(String[] args) {
    System.out.println("Enter any integer number !");
    Scanner sc = new Scanner(System.in);
    int number = sc.nextInt();
    String binary = Integer.toBinaryString(number);

    while (binary.length() < 8) {
      binary = "0" + binary;
    }
    System.out.println("Binary number of " + number + " is : " + binary);
  }
}
