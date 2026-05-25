package PageObject;

import java.util.Arrays;

public class programmtest {

	public void leanthofstring() {
		String name = "Kirtesh";
		int leanth;
		leanth = name.length();
		System.out.println(leanth);
	}

	public void ReverseString() {

		String name = "Kirtesh";
		String revese = "";

		for (int i = name.length() - 1; i >= 0; i--) {
			revese = revese + name.charAt(i);

		}
		System.out.println(revese);

	}

	public void BiggestNumber() {

		int a = 10;
		int b = 11;
		int c = 9;

		if (a > b && a > c) {
			System.out.println("a is biggest");
		}
		if (b > a && b > c) {
			System.out.println("b is biggest");
		} else {
			System.out.println("c is biggest");
		}

	}

	public void aastring() {

		String a = "$ 45.99";
		String b = "$ 101";

		String replacea = a.replace("$ ", "");
		String replaceb = b.replace("$ ", "");
		double valuea = Double.parseDouble(replacea);
		double valueb = Double.parseDouble(replaceb);
		System.out.println(valuea + valueb);
	}
	
	public void biggestinarray()
	{
		int[]arr= {10,20,30,40};
		
		int largest= arr[0]; 
		
		for (int i=1;i<arr.length;i++)
		{
			if (arr[i]>largest)
				largest=arr[i];
		}
		System.out.println("largetst is" +largest);
	}
	
	public void duplicate()
	{
		int []arr= {1,1,2,3,4,2,5,6,7,3};
		Arrays.sort(arr);
		
		for(int i=1; i<arr.length;i++)
			
		{
			if (arr[i]==arr[i-1])
			{
				System.out.println(arr[i]+"");
			}
		}
		
	}
	
	public void switches()
	{
		int n=1;
		
		switch(n)
		{
		case 1:
		System.out.println("monday");
		break;
		
		case 2:
			System.out.println("tuesday");
			break;
		
		}
		
	}
	
	
	

	public static void main(String[] args) {

		programmtest pt = new programmtest();
		pt.leanthofstring();
		pt.ReverseString();
		pt.BiggestNumber();
		pt.aastring();
		pt.biggestinarray();
		pt.duplicate();
		pt.switches();

	}
	
	
	

}
