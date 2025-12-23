package com.org.java.String;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FindTheCharacterstartwithString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="Hello Welcome To Happy New Year";
		List<String> startNameRecord=Arrays.stream(s.split(" ")).filter(s1->s1.startsWith("H")).collect(Collectors.toList());
		System.out.println(startNameRecord);
		

	}

}
