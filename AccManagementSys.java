import java.util.Scanner;


class AccManagementSys{
	private String name;
	private int accNo;
	private long phNo;
	private double initDeposit;
	
	
	public int getName(){
		return name;
	}
	
	public void setName(String name){
		this.name = name;
	}
	
	public int getName(){
		return name;
	}
	
	public void setName(String name){
		this.name = name;
	}
	
	public int getName(){
		return name;
	}
	
	public void setName(String name){
		this.name = name;
	}
	
	public int getName(){
		return name;
	}
	
	public void setName(String name){
		this.name = name;
	}
	
	
}



class Main{
	public static void main(String args[]){
		
		Scanner sc = new Scanner(System.in);
		
		//Display Menu
		while(true){
			System.out.println("***** Welcome to The LoLo Bank *****");
			System.out.println("1. Create Account");
			System.out.println("2. Deposit Amount");
			System.out.println("3. Withdraw Amount");
			System.out.println("4. Transfer Money");
			System.out.println("5. View Account Details");
			System.out.println("6. Generate Monthly Statement");
			
			int choice = sc.nextInt();
			
			
			//Display methods
			switch(choice){
				
				case 1:
				System.out.println("Enter Account type");
				System.out.println("1. Savings Account");
				System.out.println("2. Current Amount");
				
				int choice1 = sc.nextInt();
				if(choice1==1){
					
					System.out.println("Enter your name");
					String name = sc.next();
					
					System.out.println("Enter your Acc Number");
					int accNo = sc.nextInt();
					
					
					System.out.println("Enter mobile Number");
					long phNo = sc.nextLong();
					
					System.out.println("Enter Initial Deposit");
					double initDeposit = sc.nextDouble();
					
					if(initDeposit<1000){
						System.out.println("Minimun Bal should be 1000");
					}else{
						System.out.println("Saving Account Created");
					}
					
					
					
					
				}
			}
			
		}
		
		
	}
}