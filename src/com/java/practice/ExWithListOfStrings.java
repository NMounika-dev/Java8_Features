package com.java.practice;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.function.Function;

public class ExWithListOfStrings {

	public static void main(String args[]) {
		
		List<String> listData = Arrays.asList("Apple","Mango","Banana","apple");
		
		//1. count word occurrences in the given  list 
		
		Map<String,Long> wordCount = listData.stream()
				.map(String :: toUpperCase)
				.collect(Collectors.groupingBy(Function.identity(),  Collectors.counting()));
		System.out.println("wordCount --->"+wordCount);
		
		//2. group string by there  length
		
		Map<Integer,List<String>> gropData = listData.stream()
				.map(String :: toUpperCase)
				.collect(Collectors.groupingBy(String :: length));
		
		System.out.println("\ngropData By length--->"+gropData);
		
		// sort the list of string alphabetically and reverse order
		
		List<String> assendingOrder = listData.stream()
				.map(String :: toUpperCase)
				.sorted()                  //.sorted(Comparator.reverseOrder())
				.collect(Collectors.toList());
		System.out.println("\nassendingOrder --->"+assendingOrder);
		
		// print longest length word
		
		String logestWord = listData.stream()
				.max(Comparator.comparingInt(String :: length))
				.orElse("No word");
		System.out.println("\nlogestWord --->"+logestWord);
		
		// find name starts with M
		
		List<String> names = listData.stream()
				.map(String:: toUpperCase)
				.filter(name -> name.startsWith("M") || name.endsWith("A"))
				.sorted()
				.collect(Collectors.toList());
		System.out.println("names --->"+names);
		
		// concatenate list of strings using joining
		
		String concData = listData.stream()
				.collect(Collectors.joining(" "));
		System.out.println("concData --->"+concData);
		
		Optional<String> name = Optional.ofNullable(null);
		System.out.println(name.orElse("Default Name"));
		
		
	}
}
