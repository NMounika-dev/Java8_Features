package com.java.practice;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

// FlatMap - flatten nested data structures (like list of lists) into a single stream and then process them.
// map() : output - Stream of objects, use case -1-to-1 mapping
// FlatMap :  output - Flattened Stream, use case -1-to-may mapping

public class ExWithFlatMap {

	public static void main(String args[]) {
		
		List<List<Integer>>  numb = Arrays.asList(
				Arrays.asList(1,2,3),
				Arrays.asList(4,5,6,7));
		
		List<Integer>  flatList = numb.stream()
				.flatMap(List :: stream) // flatMap(l -> l.stream())
				.collect(Collectors.toList());
		
		System.out.println("flatList --->"+flatList);
		
		List<List<String>> data = Arrays.asList(
				Arrays.asList("A","B","C"),
				Arrays.asList("D","F","G","H"));
		
		List<String> dataFlat = data.stream()
				.flatMap(List:: stream)
				.collect(Collectors.toList());
		System.out.println("dataFlat --->"+dataFlat);
	}
}

// System.out.println  Explanation: "Use the System class → access the output stream → call the method to print data with a new line”
// System is a class in the in the java.lang.System class package. it provides access to system-level resources.
// Out is an static variable inside the system & its an obj of the PrintStram cls - It represents the standard output stream
// println() is a method of PrintStream. -- It prints the value and moves the cursor to the next line.
