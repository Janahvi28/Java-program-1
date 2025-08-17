package Employee;
public class Emp2
{
	public static void main(String[] args)
	{
		Employee e1=new Employee("abc",100,50000);
		Employee e2=new Employee("DEF",101,50000);
		System.out.println("Initial Employee Details:");
		e1.displayDetails();
		e2.displayDetails();
		e1.increasesalary(10);
		e2.increasesalary(10);
		System.out.println("Updated employee details:");
		e1.displayDetails();
		e2.displayDetails();
	}
}
