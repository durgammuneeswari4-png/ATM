import java.util.Scanner;

package Desicion;

public class Create_Bank {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Welcome to Ayshuru  Bank.🏦");
		System.out.println("Create an Account..🧾");
		
		System.out.print("Enter Name :");
		String name=sc.next();
		
	String password="Muni@123";
		int card_no=12345;
		int pin=2225;
		double Main_Balance=0;
		System.out.println("Account Created Successful....");
		
	boolean status=true;
	
	while(status) {
		int account_no=12345;

	if(account_no==card_no) {
	
	
	System.out.println("Select options :");
	System.out.println("1 : Account Details");
	System.out.println("2 :Deposite");
	System.out.println("3 :Withdraw");
	System.out.println("4 :Check balance");
	System.out.println("5 :Exit...!");
	
	System.out.print("Enter your option :");
	int option=sc.nextInt();
	
	
	switch(option) {
	case 1:{System.out.println("Accout name :" +name);
	System.out.println("Account no :"+account_no);
	}
	break;
	case 2:{
	
		System.out.println("Enter deposite :" );
		int  d=sc.nextInt();
		
			if(d>0) {
				System.out.println(d + " Rs Credited Sucessfully..");
				Main_Balance+=d;
				System.out.println("Main_Balance:" +Main_Balance);
			}
			else {
				System.out.println("Amount should be greaterr than 0");
			}
	}
	break;
	case 3:{
		System.out.println("Enter withdraw Amount");
		int wt=sc.nextInt();
		if(Main_Balance >=wt) {
			int i=0;
			
			for(i=0;i<3;i++) {
				System.out.println("Enter pin number");
				int pinno=sc.nextInt();
			
				if(pinno==pin) {
					Main_Balance -= wt;
					System.out.println(wt+" Rs withdrawn from your account succeffully");
					System.out.println("main _balance:" +Main_Balance);
					break;
				}
			
				else {
					System.out.println("incorrect  Pin Number");
				}
			}
			
	if(i>3) {
		System.out.println("Enter from Beginning");
		
	}
		
	}
		else {
			System.out.println("Insufficient Balance");
		}
	}
	break;
	case 4:System.out.println("Check Balance :"+Main_Balance);
	break;
	case 5:{
		System.out.println("Thank you for Creating Account in our Bank");
	System.exit(0);
	}
	break;
	default :{
		System.out.println("Invalid Account Number");
	}
	}
	}
	else {
		System.out.println("Invalid Card Number");
		status=false;
	}
	
	}
	}
	}

