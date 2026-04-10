package com.java.practice;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.Map;
import java.util.function.Function;
public class ExWithStringData {
	
	public static void main(String args[]) {
		
		// String to Stream  conversion Arrays.stream()
		String data = "Java is awesome";
		
		// word count
		  Map<String, Long> WordCount = Arrays.stream(data.split(" "))
		  .collect(Collectors.groupingBy(w -> w, Collectors.counting())); //  Function.identity() or w -> w,
		  
		  System.out.println("Word count --->"+WordCount);
		  
	  // Find Char count in the String Interview Question
		  String name = "Mounika";
		  
          Map<Character,Long>  charFreq = name.chars() // convert String IntStream of Ascii values 
        		  .mapToObj(c -> (char) c) // convert int to char object
        		  .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        	
          System.out.println("charFreq --->"+charFreq);
          
      // Find char count using split    
          Map<String, Long> charcount = Arrays.stream(name.split(""))
     	           .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

          System.out.println("charDa -->"+charcount);
          
			
           String s = "MounikaMounika";
           Map<Character,List<Integer>> indexMap =  IntStream.range(0, s.length()) // Generate the indexes
        		   .boxed() // convert IntStream to stream
                  .collect(Collectors.groupingBy(i -> s.charAt(i), LinkedHashMap :: new, Collectors.toList()));
           System.out.println("TCS Project CME Interview :\n print the indexes :");
           indexMap.forEach((ch, index) -> {
        	   System.out.println(ch + " <->" +index); 
           });
           
     
      // Find char  count in the List Interview Question			  
		  List<String> listdata = Arrays.asList("Mouni","Leela");
		  
		  
		  Map<Character, Long> charData = listdata.stream()
				  .flatMap(str ->  str.chars().mapToObj(c  -> (char) c)) // return a intStream of char value. convert all strings to characters object & flatten the list 
				  .collect(Collectors.groupingBy(c -> c, Collectors.counting()));
		  System.out.println("HCL Interviwe-->"+charData);
	  
		  
	 // Find the char count in the String format	  
		  Map<String, Long> listChar = Arrays.stream(listdata.toString().split(""))  // convert list to string and split
    	           .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

		  System.out.println("listChar -->"+listChar);
    			  
	// Find the Duplicate values	  
			 String momName ="LeelaNarisetti";
			 
			 List<String> DupChar = Arrays.stream(momName.split(""))
					           .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))  //it returns the map so for working with streams need to convert it into the streams and perform the operation.
					           .entrySet().stream()
					           .filter(count -> count.getValue() > 1)  
					           .map(Map.Entry ::getKey)
					           .collect(Collectors.toList());
			 System.out.println("DupChar -->"+DupChar);
			 
	//First Occurrence of non repeated character Note: LinkedHashMap it preserves the insertion order so used the linkedhashMap object		 
			 String FirstNonRepChar = Arrays.stream(momName.split(""))
			           .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
			           .entrySet().stream()
			           .filter(count -> count.getValue() == 1)
			           .findFirst().get().getKey();
	         System.out.println("FirstNonRepChar -->"+FirstNonRepChar);
			 
			 List<String> FirstNonRepChars = Arrays.stream(momName.split(""))
			           .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
			           .entrySet().stream()
			           .filter(count -> count.getValue() == 1)
			           .map(Map.Entry ::getKey)
			           .collect(Collectors.toList());
	         System.out.println("IMP FirstNonRepChar -->"+FirstNonRepChars);
	         
	         
	         // equlas and hascode
	         
	         String s1 = "Mouni";
	         //String s2 = "Mouni";
	         StringBuffer sb = new StringBuffer("Mouni");
	         System.out.println("equals methos --->"+s1.equals(sb)); //  SBuff or SBulder .equals is reference comparision.
	         System.out.println("Double equals---->"+(s1==sb.toString()));
	         System.out.println(s1.hashCode()+" - "+sb.hashCode());
	         
	         // Check given String is palandrom or not
	         
	         String sdata = "Madam";
	         
	         if(new StringBuffer(sdata).reverse().toString().equalsIgnoreCase(sdata)){
	        	System.out.println("palandrom --> "+new StringBuffer(sdata).reverse().toString()); 
	         }else {
	        	System.out.println("Not a paladrom --> "+new StringBuffer(sdata).reverse()); 
	         }
	}

}
