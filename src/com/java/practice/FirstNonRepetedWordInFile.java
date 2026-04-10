package com.java.practice;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class FirstNonRepetedWordInFile {

	public static void main(String[] args) throws IOException {

		
		Path url = Paths.get("C:\\Users\\dell\\Downloads\\InputText.txt");
		
		String content = Files.readString(url);
		
		Map<String, Long> map = Arrays.stream(content.split("\\s+"))
				.collect(Collectors.groupingBy(word -> word, LinkedHashMap :: new, 
						Collectors.counting()));
		
		System.out.println("Map Result : "+map);	
		
		String result = map.entrySet().stream()
				.filter(e -> e.getValue() ==1)
				.map(Map.Entry:: getKey)
				.findFirst()
				.orElse("No word");
		
		System.out.println("Final Result : "+result);		
	}

}
