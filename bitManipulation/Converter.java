public class Converter {

  // Function to convert decimal to binary (manual logic)
  public static String toBinary(int number) {
    String binary = "";
    while (number > 0) {
      int remainder = number % 2;
      binary = remainder + binary; // build binary string
      number = number / 2;
    }
    // if number was 0
    if (binary.equals("")) {
      binary = "0";
    }
    return binary;
  }

  // Function to convert binary string to decimal (manual logic)
  public static int toDecimal(String binary) {
    int decimal = 0;
    int power = 1; // 2^0 initially

    // read from right to left
    for (int i = binary.length() - 1; i >= 0; i--) {
      char bit = binary.charAt(i);
      if (bit == '1') {
        decimal += power;
      }
      power *= 2;
    }
    return decimal;
  }

  // Main function
  public static void main(String[] args) {
    int num = 5;
    String binary = toBinary(num);
    System.out.println(num + " in binary: " + binary);

    String bin = "101";
    int decimal = toDecimal(bin);
    System.out.println(bin + " in decimal: " + decimal);
  }
}
