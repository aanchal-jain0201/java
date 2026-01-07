// simple maximum number program

import java.util.*;
class maxnumber
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter two number :");
		int a=sc.nextInt();
		int b=sc.nextInt();
		
		int max=(a>b)?a:b;//ternanry operator
		System.out.println("maximum number is :"+max);
		
		sc.close();
	}
}