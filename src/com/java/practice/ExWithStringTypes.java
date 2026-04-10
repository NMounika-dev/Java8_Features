package com.java.practice;

public class ExWithStringTypes {

	public static void main(String[] args) {

		// Immutable : once the object created we can't modify it. Can reassign(New object will be created)
		//1. Immutable, Thread-safe, Performance-Slow, Use Case - Fixed data(passwords)
		String s = "Hello";
		System.out.println(s+"\n"+s.hashCode()); 
		s = "Hi";
		s.concat("World");

		System.out.println(s+"\n"+s.hashCode()); // Hello
		
		s=s.concat(" World");
		
		System.out.println(s+"\n"+s.hashCode()); // Hello World
		
		//2. Mutable, Thread-safe, Performance-Medium, Use Case - Multi-thread 
		
		StringBuffer sbt = new StringBuffer("Hello");
		sbt.append(" World");

		System.out.println(sbt); 
		
		//3.Mutable,  NotThread-safe, Performance- Fast, Use Case - Single-thread
		
		StringBuilder sb = new StringBuilder("Hello");
		sb.append(" World");

		System.out.println(sb);
		
		System.out.println("\nintern() method reuse string objects from pool");
		String s1 = new String("Mounika");
		String s2 = s1.intern();
		
		System.out.println(s2 == "Mounika");
		
	}

}
