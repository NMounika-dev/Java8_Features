package com.java.practice;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.stream.Collectors;

public class ExWithMap {

	public static void main(String args[]) {
		
		//capgemini interview question
	Map<String, Double> studetails = new HashMap<>();
	
	studetails.put("Mouni" , 97.7);
	studetails.put("Leele" ,87.7);
	// Based on name fetch the data
	Optional<Double> percentage = studetails.entrySet().stream()
			.filter(name ->name.getKey().equalsIgnoreCase("Mouni"))
			.map(Map.Entry :: getValue)
			.findFirst();
			
	if(percentage.isPresent()) {
		System.out.println("Mouni percentage -->"+percentage);
	}else {
		System.out.println("Mouni not there");
	}
  
	// HashMap with Employee (key = Age, value = Name), sort by key and value
	Map<Integer, String> map = new HashMap<>();
	map.put(30, "Anil");
	map.put(25, "Ravi");
	map.put(40, "Suresh");

	// Sort by Key
	map.entrySet().stream()
	   .sorted(Map.Entry.comparingByKey())
	   .forEach(System.out::println);

	// Sort by Value
	List<Entry<Integer, String>> data = map.entrySet().stream()
	   .sorted(Map.Entry.comparingByValue())
	   .collect(Collectors.toList());
	System.out.println("Value Sort -->"+data);
	}
}
