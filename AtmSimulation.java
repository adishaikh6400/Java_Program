import java.util.Scanner;


class AtmSimulation{
	int accBal = 50000;
	
	public int getAccBal(){
		return accBal;
	}
}

class Main{
	public static void main(String args[]){
		
		Scanner sc = new Scanner(System.in);
		AtmSimulation atm = new AtmSimulation();
		
		do{
			System.out.println("==== ATM MENU ====");
			System.out.println("1. Check Balance");
			System.out.println("2. Deposit Balance");
			System.out.println("3. Withdraw Balance");
			System.out.println("4. Mini Statement");
			System.out.println("5. Exit");
			
			System.out.println("Enter choice");
			int choice = sc.nextInt();
		}while(choice == 5){
			switch(choice){
				case 1:
				System.out.println("Current Balance: " +atm.getAccBal());
				break;
				
				case 2:
				System.out.prinln("Enter the amt you want to deposit");
				int amt = sc.nextInt();
				System.out.println("Deposit Balance: " +atm.getAccBal()+ amt);
				break;
				
			}
			
		}
		
	}
}