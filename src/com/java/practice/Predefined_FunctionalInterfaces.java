package com.java.practice;

import java.util.Optional;
import java.util.Random;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Stream;

// TCS MOCK Interview
public class Predefined_FunctionalInterfaces {

	// FI is used for call the Lambda Expressions
	// Lambda Expressions are used for implement the abstract methods inside the functional interfaces.

	public static void main(String[] args) {

		//1. Predicate<T> boolean valued function of single argument : test() -Condition check
		// filter(),allMatch(),anyMatch(),noneMatch() -  its used the Predicate internally
		
		Predicate<Integer> p = i -> i%2 ==0;
		System.out.println("Predicate:\nCheck input is even or odd --> "+p.test(70));
		
		//2. Function<T,R> Take ip and return op : apply() - Transform
		// map(), flatMap(), -  its used the Function internally
		
		Function<Integer, Integer> f = num -> num * num;
		System.out.println("Function:\nSquere of the number -->"+f.apply(7));
		
		//3. Consumer<T> take in the ip and perform operation : accept() - Consume/print
		// forEach(), peek() -  its used the Function internally
		
		Consumer<String> c = s->System.out.println("Consumer:\n taken data stored in the DB -->"+s);
		c.accept("Leela");
		c.accept("Mounika");
		
		//4. Supplier<T> won't take ip, its returns the op. : get() -Provide data
		// orElseGet(), generate() 
		Supplier<String> s = ()->{
			String otp =  "";
			for(int i = 0; i<=7; i++) {
				otp = otp+(int)(Math.random()*10);
			}
			return otp;
		};
		System.out.println("\nSupplier:\nGenerate OTP -->"+s.get());
		
		Supplier<Integer> otp1 = () -> new Random().nextInt(10000);

		System.out.println(otp1.get());
		
		// Example 2 for Supplier
		Stream.generate(() -> Math.random())
	      .limit(5)
	      .forEach(System.out::println);
		
		// Example 3 for Supplier
		Optional<String> nam = Optional.ofNullable(null);
		String result = nam.orElseGet(() -> "Default Name");
        System.out.println("Supplier  Example -->"+result);
	}

}
