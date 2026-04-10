package com.java.practice;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
class Employee{
	
	 int id;
	 String name;
	 double salary;
     String desig;
	
	Employee(int id, String name, double salary,String desig){
		this.id = id;
		this.name = name;
		this.salary = salary;
		this.desig =desig ;
	}
	
	public int getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	
	public String getDesig() {
		return desig;
	}
	
	public double getSalary() {
		return salary;
	}
	@Override
	public String toString() {
		return " Id: "+id +" Name: "+name +" Salary: "+ salary+ " Desig:"+desig;
	}

}
public class ExWithEmployeeData {

	public static void main(String[] args) {
	
		List<Employee> empDetails = Arrays.asList(
				new Employee(101,"Leela",700000,"SelfEmp"),
				new Employee(103,"Mouni",770000,"Dev"),
				new Employee(102,"Charan",650000,"QA"),
				new Employee(104,"Arjun",690000,"HR"),
				new Employee(105,"Muni",730000,"Dev"),
				new Employee(106,"Appu",670000,"QA"),
				new Employee(107,"Srikanth",660000,"QA"));
		
		
		List<Employee> empDataBasedOnId = empDetails.stream()
				.sorted(Comparator.comparingInt(e -> e.getId()))
				.collect(Collectors.toList());
		
		System.out.println("empDataBasedOnId --->"+empDataBasedOnId);
		
		List<Employee> empDataBasedOnSalary = empDetails.stream()
				.sorted(Comparator.comparingDouble(e ->e.salary))
				.collect(Collectors.toList());
		
		System.out.println("\nempDataBasedOnSal -->"+empDataBasedOnSalary);
		
		List<Employee> empDataBasedOnName = empDetails.stream()
				.sorted(Comparator.comparing(e -> e.name))
				.collect(Collectors.toList());
		
		System.out.println("\nempDataBasedOnNam -->"+empDataBasedOnName);
		
		List<Employee> empDataBasedOnDep = empDetails.stream()
				.filter(e -> "HR".equalsIgnoreCase(e.desig))
				.collect(Collectors.toList());
		
		System.out.println("\nempDataBasedOnDep -->"+empDataBasedOnDep);
		
		List<Employee> empDataBasedOnInc = empDetails.stream()
				.filter(e -> e.salary >=700000)
				.collect(Collectors.toList());
		
		System.out.println("\nempDataBasedOnInc -->"+empDataBasedOnInc);
		
		List<Employee> empDataBasedonNam =  empDetails.stream()
				.filter(e -> e.getName().equals("Leela"))
				.collect(Collectors.toList());
		System.out.println("\nTCS CME empDataBasedonNam -->"+empDataBasedonNam);
		
		List<String> empDataBasedonFirstLetter =  empDetails.stream()
				.filter(e -> e.getName().startsWith("L"))
				.map(e -> e.getName().toUpperCase())
				.collect(Collectors.toList());
		System.out.println("\nempDataBasedonFirstLetter -->"+empDataBasedonFirstLetter);
		
		// First highest salary emp details in the each Department - Java  techie(JPMorgan)  
		
		Map<String, Optional<Employee>> empdata = empDetails.stream()
				.collect(Collectors.groupingBy(Employee::getDesig,
						Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary))));
		System.out.println("\n1st highest salary empdata--->"+empdata);
		
		empdata.forEach((dep,emp) 
				->System.out.println(dep+" - "+emp.get()));
		
		// 2nd highest salary in the each Department
		Map<String, Optional<Employee>> empdata2 = empDetails.stream()
				.collect(Collectors.groupingBy(Employee::getDesig,
					Collectors.collectingAndThen(Collectors.toList(), list  ->  list.stream()
							.sorted(Comparator.comparingDouble(Employee::getSalary)
							.reversed())
							.skip(1)
							.findFirst())));
		System.out.println("\nempdata2--->"+empdata2);
	
		}
}
