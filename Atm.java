public class Atm {  

  private double balance = 20000;       
  // void — does work, returns nothing:     
  public void printReceipt(String accountName, double amount) {     

    System.out.println("================================");        
    System.out.println("  EQUITY BANK" + " — " +  "TRANSACTION");         
    System.out.println("================================"); 

    System.out.printf("  Account:    %s%n", accountName);        
    System.out.printf("  Amount:     KES %,.2f%n", amount);       
    System.out.printf("  Balance:    KES %,.2f%n", balance);  

    System.out.println("================================");   

    // No return statement needed for void methods     
  }      
  //void with early return — exits immediately:    

  public void withdraw(double amount) {         
    if (amount <= 0) {            
      System.out.println("Error: Amount must be positive.");   
      return;   // exit early — no further code runs         
      // 
    }       

    if (amount > balance) {   

      System.out.println("Error: Insufficient funds.");  

      return;        
    } 
    
    if(amount < balance ){

      
      balance  =  balance - amount; 
      System.out.println("Balance Kshs " + balance); 
      System.out.printf("Withdrew KES %,.2f successfully.%n", amount);    
    }
  }
} 
  