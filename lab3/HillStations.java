//import java.util.*;
class HillStation{
	void location()
	{
		System.out.println("location is :");
	}
	void famousfor()
	{
		System.out.println("famous for");
	}	
}
class Manali extends HillStation{
	@Override
	void location()
	{
		System.out.println("manali is himachal pradesh");
	}
	@Override
	void famousfor()
	{
		System.out.println("it is famous for hadima temple and advanture sports");
	}
}
class Musoories extends HillStation{
	@Override
	void location()
	{
		System.out.println("musoories is in uttarakhand");
	}
	@Override
	void famousfor()
	{
		System.out.println("it is famous for education institutions");
	}
}
class Gulmarg extends HillStation{
	@Override
	void location()
	{
		System.out.println("gukmarg is in j&k");
	}
	@Override
	void famousfor()
	{
		System.out.println("it is famous for skiing ");
	}
}	
public class HillStations{
	public static void main(String args[])
	{
		HillStation h;
		System.out.println("location is :");
		System.out.println("famous for");
		
		h = new Manali();
		h.location();
		h.famousfor();
		
		h = new Musoories();
		h.location();
		h.famousfor();
		
		h = new Gulmarg();
		h.location();
		h.famousfor();
	}
}
