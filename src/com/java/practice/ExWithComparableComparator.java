package com.java.practice;

import java.util.Collections;
import java.util.List;
import java.util.*;

class Employe implements Comparable<Employe>{
	
	int id;
	String name;
	
	Employe(int id, String name){
		this.id =id;
		this.name =name;
	}

	
	public int getId() {
		return id;
	}


	public String getName() {
		return name;
	}


	@Override
	public int compareTo(Employe other) {
		return Integer.compare(this.id, other.id);   //return this.id = other.id;
	}
	
	
	@Override
	public String toString() {
		return " ID: "+id+" Name: "+name;
	}
}

// 1. Comparable - compareTo() : Single sorting sequence(ID)
// 2. Comparator - compare()  : Multiple sorting sequence(Names)

class NameComparator implements Comparator<Employe>{
	
	@Override
	public int compare(Employe obj1, Employe obj2) {
		return obj1.getName().compareTo(obj2.getName());
	}
}

class IdAndNameComparator implements Comparator<Employe>{
	
	@Override
	public int compare(Employe e1, Employe e2) {
		
		if(e1.getId() == e2.getId()){ // return 0 ID compare
		   return e1.getName().compareTo(e2.getName()); // If ID is same than compare to name. here String cls implements the compaeTO() method. so no need to compare manually. 
		}else if(e1.getId() > e2.getId()){
			return 1;
		}else {
			return -1;
		}
	}
}

public class ExWithComparableComparator {

	public static void main(String[] args) {
		
		List<Employe> empList = new ArrayList<Employe>();
		
		empList.add(new Employe (102, "Mouni"));
		empList.add(new Employe (102, "Mahi"));
		empList.add(new Employe (101, "Leela"));
		empList.add(new Employe (104, "Chaithu"));
		empList.add(new Employe (103, "Prasad")); 
		
		
		
		Collections.sort(empList);  //single sorting sequence. Employe cls sort by id.
		
		System.out.println("Empdetails Based on Id : "); 
		for(Employe eId : empList) {
			System.out.println(eId);
		}
		
		Collections.sort(empList, new NameComparator()); //multiple sorting sequence
		
		System.out.println("\nEmpdetails Based on Name : ");
		for(Employe eName : empList) {
			System.out.println(eName);
		}
		
        Collections.sort(empList, new IdAndNameComparator());  // Based on ID then Name
		
        System.out.println("\nEmpdetails Based on ID Then Name : ");
		for(Employe eName : empList) {
			System.out.println(eName);
		}
	}

}