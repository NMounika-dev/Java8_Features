package com.java.globalpayment;

public class Transaction {

	    String cardNumber;
	    double amount;

	    Transaction(String cardNumber, double amount) {
	        this.cardNumber = cardNumber;
	        this.amount = amount;
	    }

	    public String getCardNumber() {
	        return cardNumber;
	    }

}
