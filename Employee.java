package Employee;
public class Employee
{
	String name;
	int id;
	double salary;
	Employee (String name,int id,double salary)
	{
		this.name=name;
		this.id=id;
	    this.salary=salary;
	}
		void displayDetails()
		{
			System.out.println("Employee ID:"+id);
			System.out.println("Name:"+name);
			System.out.println("Salary:"+salary);
			System.out.println("Employee details are:");
		}
		void increasesalary(double percentage)
		{
			double increment=(salary*percentage)/100;
			salary=salary+increment;
			System.out.println(name+"salary increased by"+percentage+"%");
		}
	}

	
