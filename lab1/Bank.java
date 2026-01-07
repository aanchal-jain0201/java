class Bank{
double amount;

Bank(){
	amount=10000;
}
void withdraw(double withdrawalAmount){
String msg=(withdrawalAmount <=amount)?"withdrawal success":"insufficient balance";
System.out.println(msg);	

	if(withdrawalAmount <=amount)
	{
		amount -= withdrawalAmount;
	}
}
void deposit(double depositAmount){
	amount += depositAmount;
	System.out.println("deposited amount :"+depositAmount);
}
void display(){
	System.out.println("total amount :"+amount);
}
public static void main(String args[]){
	Bank b1=new Bank();
	b1.withdraw(3000);
	b1.deposit(5000);
	b1.display();
}
}