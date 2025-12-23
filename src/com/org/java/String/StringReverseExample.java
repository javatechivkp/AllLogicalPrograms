package com.org.java.String;

public class StringReverseExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="level";
		int length=str.length();
		String rev="";
		for(int reverse=length-1;reverse>=0;reverse--) {
			//System.out.print(str.charAt(reverse));
			rev=rev+str.charAt(reverse);
		}
		System.out.println("reverse string is::"+rev);
		if(str.equals(rev)) {
			System.out.println("is pildrome");
			
		}
		else {
			System.out.println("is not pildrome");
		}

	}

}
