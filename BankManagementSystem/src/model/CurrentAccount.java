package model;

public class CurrentAccount extends Account{
	
	double OVERDRAFT_AMOUNT = 5000;
	public CurrentAccount(int id, Customer customer, double balance) {
		
		super(id, customer, balance);
	}

	@Override
	public boolean withdraw(double amount) {
		if(balance-amount>=-OVERDRAFT_AMOUNT) {
			balance-=amount;
			return true;
		}
		return false;
	}

}
