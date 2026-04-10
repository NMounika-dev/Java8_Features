package com.java.globalpayment;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Payment {

	public static void main(String[] args) {

		List<Transaction> transactions = List.of(
			    new Transaction("CARD1", 100),
			    new Transaction("CARD1", 200),
			    new Transaction("CARD1", 150),
			    new Transaction("CARD1", 120),
			    new Transaction("CARD1", 130),
			    new Transaction("CARD1", 140),
			    new Transaction("CARD1", 170),

			    new Transaction("CARD2", 300),
			    new Transaction("CARD2", 400),

			    new Transaction("CARD3", 500),
			    new Transaction("CARD3", 600),
			    new Transaction("CARD3", 700),
			    new Transaction("CARD3", 800),
			    new Transaction("CARD3", 900),
			    new Transaction("CARD3", 1000)
			);
		// 1. Calculate frequency of transactions per card
		 Map<String, Long> freqofTrans= transactions.stream()
		  .collect(Collectors.groupingBy(Transaction :: getCardNumber, Collectors.counting()));
         System.out.println("Transaction Frequency:"+freqofTrans);
         
        //2. Identify cards with unusually high frequency more than 5 transactions
         
         List<String> highFrqtransCards = freqofTrans.entrySet().stream()
                		  .filter(e ->e.getValue() >5)
                		  .map(Map.Entry :: getKey)
                		  .collect(Collectors.toList());
         System.out.println("High Frequency transaction Cards:"+highFrqtransCards);
         
         // 3.Summary Report
         System.out.println("---- Summary Report ----");
         
         freqofTrans.forEach((card, count) -> {
        	 String status = count > 5 ? "High frq" : "Normal";
        	 System.out.println("Card: "+ card +" Transaction Count: "+ count +" Status: "+ status);
         });
	}
}
