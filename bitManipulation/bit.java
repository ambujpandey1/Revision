public class bit {

  // find the bit value of given index postion
  static void getBit(int n, int pos) {
    int bitMask = 1 << pos;
    if ((n & bitMask) == 0) {
      System.out.println("Bit was zero!.");
    } else {
      System.out.println("Bit was one!.");
    }
  }

  // set the bit value for given index postion as one
  static void setBit(int n, int pos) {
    int bitMask = 1 << pos;
    int ans = n | bitMask;
    System.out.println("New Value after set the bit is " + ans);
  }

  // clear the bit means the given index postion bit convert in zero

  static void ClerBit(int n, int pos) {
    int bitMask = 1 << pos;
    int notBitMask = ~(bitMask);
    int newValue = n & notBitMask;
    System.out.println("After clear the bit : " + newValue);
  }

  static void updateBit(int n, int pos, int ud) {
    int bitMask = 1 << pos;
    if (ud == 1) {
      int ans = n | bitMask;
      System.out.println("New Value after update the bit is " + ans);
    } else if (ud == 0) {

      int notBitMask = ~(bitMask);
      int newValue = n & notBitMask;
      System.out.println("New Value after update the bit is : " + newValue);
    }
  }

  public static void main(String[] args) {
    int n = 5; // 0101
    int pos = 2;
    // getBit(n, pos);
    // setBit(n, pos);
    // ClerBit(n, pos);
    int ud = 0;
    updateBit(n, pos, ud);
  }
}
