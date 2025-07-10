package abstractoDefacto;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class BankAccount {
    private final String accountNumber;
    private double balance;
    private final SubAccounts type;
    private static final BufferedReader read = new BufferedReader(new InputStreamReader(System.in));
    private static BankAccount currentAccount;

    public BankAccount(String accountNumber, SubAccounts type) {
        this.accountNumber = accountNumber;
        this.type = type;
        System.out.println("Account created with the account number " + accountNumber + " as a " + type.toString().toLowerCase() + " account.");
    }

    public BankAccount() {
		this.accountNumber = "";
		this.type = null;
		// TODO Auto-generated constructor stub
	}

	public void deposit(double amount) {
        balance += amount;
        System.out.println("The following amount has been accredited to your account: " + amount);
    }

	public static BankAccount openAccount() {
	    try {
	        System.out.println("Hi, wanna open an account?\nPress (y/n): ");
	        String openAccount = read.readLine();

	        if (!"y".equalsIgnoreCase(openAccount)) {
	            System.out.println("Maybe next time.");
	            return null;
	        }

	        System.out.println("Which account type do you want?\nSelect: (1) Checking, (2) Savings");
	        String typeChoice = read.readLine();

	        SubAccounts chosenType = switch (typeChoice) { //old and new style cant be mixed, so no -> and case ..: + break; stuff in the same switch case
	            case "1" -> SubAccounts.CHECKING; //new way of writing switch case statements: safer and avoiding fallthrough without break statement
	            case "2" -> SubAccounts.SAVINGS;
	            default -> {
	                System.out.println("Invalid choice.");
	                yield null; //When a case is not a one liner, it needs to use the "yield" keyword to tell what can be returned here
	            }
	        };

	        if (chosenType == null) return null;

	        return new BankAccount("DE" + System.currentTimeMillis(), chosenType);

	    } catch (IOException e) {
	        System.out.println("Input error. Try again.");
	        return null;
	    }
	}

    public void depositDecision() {
        try {
            System.out.println("Do you want to deposit money?\nPress (y/n): ");
            String depositChoice = read.readLine();
            if ("y".equalsIgnoreCase(depositChoice)) {
                System.out.println("Enter the amount: ");
                String amount = read.readLine();
                currentAccount.deposit(Double.parseDouble(amount));
            }
        } catch (IOException e) {
            System.out.println("Input error. Try again.");
            depositDecision();
        } finally {
            System.out.println("Thank you for your transaction.");
        }
    }
    
	private double getBalance() {
		// TODO Auto-generated method stub
		return balance;
	}

    public static void main(String[] args) {
    	  BankAccount myAccount = null;

    	    // Transition happens here
    	    myAccount = BankAccount.openAccount();

    	    if (myAccount != null) {
    	        myAccount.depositDecision();
    	        System.out.println("Final balance: " + myAccount.getBalance());
    	    } else {
    	        System.out.println("Account creation failed.");
    	    }
    }
}
