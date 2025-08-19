package decisionmaking;
import java.util.*;

public class DateOfBirth {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//		System.out.println("Please ENter you Date of Birth");
		System.out.println("Please Enter your date");
		Scanner scan=new Scanner(System.in);
		int  date	=scan.nextInt();

		System.out.println("Please Enter your date month");
		Scanner scan1=new Scanner(System.in);
		int  mon	=scan1.nextInt();

		System.out.println("Please Enter your date year");
		Scanner scan2=new Scanner(System.in);
		int   year	=scan2.nextInt();


		System.out.format("%02d-%02d-%04d", date,mon,year);
		
		 String month= null;
		switch(mon) {
		
		case 1:
			month="jan";
			break;
		case 2:
			month ="feb";
			break;
		case 3:
			month ="mar";
			break;
		case 4:
			month ="apr";
			break;
		case 5:
			month ="may";
			break;
		case 6:
			month ="jun";
			break;
		case 7:
			month ="jul";
			break;
		case 8:
			month ="aug";
			break;
		case 9:
			month ="sep";
			break;
		case 10:
			month ="oct";
			break;
		case 11:
			month ="nov";
			break;
		case 12:
			month ="dec";
			break;
			
		}
		System.out.println();
		System.out.format("%02d-%s-%04d", date,month,year);


	}

}
