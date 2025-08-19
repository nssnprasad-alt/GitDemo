package decisionmaking;

import java.util.Scanner;

public class SalaryDepHike {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("Please enter the Department ");
		Scanner scan1=	new Scanner(System.in);
		String dept =  scan1.nextLine();
		System.out.println("Please enter the Salary");
		Scanner scan2=	new Scanner(System.in);
		double   sal	=scan2.nextDouble();


		if(dept.equalsIgnoreCase("IT"))
		{
			if(sal>=0 && sal<10000) {
				sal= sal+(sal*0.15);
			}
			else if(sal>=10000 && sal<20000 ) {
				sal=sal+(sal*0.25);
			}
			else if(sal>=20000 && sal<30000) {
				sal=sal+(sal*0.35);
			}
			else
			{
				sal=sal+(sal*0.4);
			}
		}
		else if (dept.equalsIgnoreCase("Non-IT"))
		{
			if(sal>=0 && sal<10000) {
				sal= sal+(sal*0.1);
			}
			else if(sal>=10000 && sal<20000 ) {
				sal=sal+(sal*0.2);
			}
			else if(sal>=20000 && sal<30000) {
				sal=sal+(sal*0.3);
			}
			else
			{
				sal=sal+(sal*0.35);
			}
		}
		else
		{
			System.out.println("Invalid depart");
		}
       System.out.println("Your salary after hike is "+ sal);
	}

}
