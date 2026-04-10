package com.java.practice;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ExWithListOfIntegers {

	public static void main(String[] args) {

		List<Integer> num = Arrays.asList(1, 3, 8, 0, 8, 7, 4);

		// Remove duplicates, sort in descending order, skip the first, then get the first (second highest)
		Optional<Integer> secHighest = num.stream()
				                          .distinct()
				                          .sorted(Comparator.reverseOrder())
				                          .skip(1)
				                          .findFirst();

		if (secHighest.isPresent()) {
			System.out.println("Second Highest Number is Present " + secHighest.get());
		} else {
			System.out.print("Second Highest Number is not Present");
		}
		
		// find max value
		int maxValue = num.stream()
				       .max(Integer :: compare) //.max(Comparator.comparing(n -> n))
				       .orElse(0);
		System.out.println("\nFind Max value  --->"+maxValue);
		
		
		// sum of even numbers
		
		int evensum = num.stream()
				.filter(n -> n%2 ==0)
				.mapToInt(Integer :: intValue)  //.mapToInt(n -> n) map out put is stream of object so need to convert in int
				.sum();
				System.out.println("evensum -->"+evensum);
				
				
		// sum of odd numbers by the use of reduce -> reduce the values until the single value
				
		int oddSum = num.stream()
				.filter(n -> n%2 != 0)
				.reduce(0,(a,b) -> (a+b)); //reduce(0, Integer:: sum)
		System.out.println("oddSum -->"+oddSum);
		
		// remove duplicates from the list
		
		List<Integer> remDup = num.stream()
				.distinct()
				.collect(Collectors.toList());
		System.out.println("remDup -->"+remDup);
		
		// double the values after the 7th number LTI Mind tree
		
		List<Integer> result = num.stream()
				.map(n -> n>7 ? n*2 : n)
				.collect(Collectors.toList());
		
		System.out.println("result --->"+result);		
				
		//Separate the even and odd numbers
		
		Map<Boolean, List<Integer>> partitionEveOdd = num.stream()
		           .collect(Collectors.partitioningBy(n -> n % 2 == 0));

		System.out.println("partitionEveOdd --->"+partitionEveOdd);
		
		//check all numbers are greater then the given number
		
		boolean verifiedNum = num.stream()
				.allMatch(n ->n>7);  // anymatch() noneMatch()
		System.out.println("verifiedNum --->"+verifiedNum);
		
		// average of the given list
		
		double avgData =  num.stream()
				.mapToInt(n -> n)
				.average()
				.orElse(0.0);
		
		System.out.println("\navgData --->"+avgData);
		
		//its asked in the interview print 1st 7 odd numbers
		List<Integer> generateOddNum = Stream.iterate(1,n-> n+2)  //Stream.iterate(0,n-> n+2) For even
				.limit(7)
				.collect(Collectors.toList());
		System.out.println("generateOddNum --->"+generateOddNum);
		
		System.out.println("\nExample for peek -  Agentio interview");
		// Peek() is used for debugging purpose after completion of every single operation 
		num.stream()
		.filter(n -> n%2 == 0)
		.peek(n -> System.out.println("After filter : "+n))
		.map(n -> n * 2)
		.peek(n -> System.out.println("After map :"+n))
		.forEach(System.out::println);
}
}