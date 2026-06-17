import java.util.Scanner;


class Employee{
	
	int empId = 1;
	String empName = "Fin";
	double sal = 10000;
	static String company = "Microsoft";
	static String empDept = "Accounts";
	String projName = "Task Management System";
	
	
	
	public String display(String fname, String lname){
		
		
		return fname +" " + lname;
		
	}
	

	
}

class Main{
	
	public static void main(String name[]){
		Scanner sc = new Scanner(System.in);
		
		Employee emp = new Employee();
		
		System.out.println("Enter First name");
		String fname = sc.next();
		
		System.out.println("Enter Last name");
		String lname = sc.next();
		
		
		System.out.println(emp.display(fname,lname));
		
		
	}
}
