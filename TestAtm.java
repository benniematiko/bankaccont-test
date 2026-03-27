public class TestAtm {


  public static void main(String[] args) {
        // 1. Create an "instance" of the Atm
        Atm myAtm = new Atm();

        // 2. Try to withdraw money (Method with input)
        myAtm.withdraw(1500.0);

        // 3. Print the receipt (Method with multiple inputs)
        myAtm.printReceipt("John Doe", 1500);
        
        // 4. Test the "early return" (Triggering an error)
        myAtm.withdraw(1800.0); 
    }
  
}
