abstract class Vaccine{
	int age;
	String nationality;
	boolean isfirstdose = false;
	Vaccine(int age,String nationality)
	{
		this.age=age;
		this.nationality=nationality;
	}
	void firstDose()
	{
		if(nationality.equalsIgnoreCase("Indian") && age >= 18)
		{
			System.out.println("firstDose taken successfully");
			System.out.println("please pay 250rs");
			isfirstdose=true;
		}
		else
		{
		System.out.println("not eligable to firstDose");
		}
	}
	// that complete the first dose after second dose 
	void secondDose()
	{
		if(isfirstdose)
		{
			System.out.println("secondDose taken successfully");
		}
		else
		{
			System.out.println("please first dose afetr second dose");
		}
	}
	
	abstract void boosterDose();
}
class VaccinationSuccessful extends Vaccine{
	VaccinationSuccessful(int age,String nationality)
	{
		super(age,nationality);
	}
		@Override
		void boosterDose()
		{
			System.out.println("boosterDose taken successfully");
		}
}
public class Vacction
{
	public static void main(String args[])
	{
		Vaccine v = new VaccinationSuccessful(18,"Indian");
		v.firstDose();
		v.secondDose();
		v.boosterDose();
	}
}