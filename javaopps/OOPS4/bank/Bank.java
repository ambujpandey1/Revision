package bank;

class Account {
  public String name;
  protected String email;
  private String password;

  // getter
  public String getPassword() {
    return this.password;
  }

  // setter
  public void setPassword(String pwd) {
    this.password = pwd;
  }
}

public class Bank {
  public static void main(String[] args) {
    Account a1 = new Account();
    a1.name = "Ambuj Pandey";
    a1.email = "ambujp2002@gmail.com";
    // a1.password = "abcd1234"; // Error: password has private access in Account

    a1.setPassword("abcd1234");
    System.out.println(a1.getPassword());
  }
}
