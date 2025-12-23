package model;

public class SavingsAccount extends Account{
	
	double MINIMUM_BALANCE = 1000;
	public SavingsAccount(int id, Customer customer, double balance) {
		super(id, customer, balance);
	}

	@Override
	public boolean withdraw(double amount) {
		if(balance-amount>=MINIMUM_BALANCE) {
			balance-=amount;
			return true;
		}
		return false;
	}

}
