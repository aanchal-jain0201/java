// Write a program to check leap year using if else.

import java.util.*;
class LeapYear
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter year :");
		int year=sc.nextInt();
		
		//check the condition in leap year
		if((year % 4 == 0 && year % 100 != 0 )||year % 400 == 0)
		{
			System.out.println(year +" leap year");
		}
		else
		{
			System.out.println(year +" not a leap year");
		}
		sc.close();
	}
}