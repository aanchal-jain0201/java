//calculate the Annual Salary for user

//parentclass
class user
{
	int id;
	String name;
	
	user(int id,String name)
	{
		this.id=id;
		this.name=name;
	}
}
//subclass and inherit to parent class
class Employee extends user{
	double salary;
	
	Employee(int id,String name,double salary)
	{
		super(id,name); // that call parent class
		this.salary=salary;
	}
	double calculateAnnualSalary(){
		return salary * 12;
	}
}

//main class 
public class AnnualSalary
{
	public static void main(String args[])
	{
		Employee emp=new Employee(1,"John",20000); // static details enter
		
		System.out.println("Emp id :"+ emp.id);
		System.out.println("Emp name :"+ emp.name);
		System.out.println("Annual Salary :"+ emp.calculateAnnualSalary());
	}
}
