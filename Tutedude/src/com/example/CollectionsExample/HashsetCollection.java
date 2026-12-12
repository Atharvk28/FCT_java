package com.example.CollectionsExample;

import java.util.HashSet;
import java.util.Set;

public class HashsetCollection {

	public static void main(String[] args) {
		
		Set<SmartPhone>set = new HashSet<SmartPhone>();
		
		set.add(new SmartPhone("Samsung","F35",17000));
		set.add(new SmartPhone("Nokia","A19",23000));
		set.add(new SmartPhone("Oppo","j9",75000));
		set.add(new SmartPhone("Samsung","S23",123000));
		set.add(new SmartPhone("Nokia","A19",23000));
		
		for(SmartPhone a : set) {
			System.out.println(a);
		}
	}

}
