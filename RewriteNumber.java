// package import missing
import java.util.Scanner;
public class RewriteNumber {
	public static void main( String args[] ) {
	    Scanner in = new Scanner( System.in );

	    System.out.println( "Enter an integer between 0 and 9" );
	    int num = in.nextInt();
	    

		if (num == 0) {
			System.out.println("You entered zero");
		} else if (num == 1) {
			System.out.println("You entered one");
		} else if (num == 2) {
			System.out.println("You entered two");
		} else if (num == 3) {
			System.out.println("You entered three");
		} else if (num == 4) {
			System.out.println("You entered four");
		} else if (num == 5) {
			System.out.println("You entered five");
		} else if (num == 6) {
			System.out.println("You entered six");
		} else if (num == 7) {
			System.out.println("You entered seven");
		} else if (num == 8) {
			System.out.println("You entered eight");
		} else if (num == 9) {
			System.out.println("You entered nine");
		} else {
			System.out.println("Invalid input. Please enter an integer between 0 and 9.");
		}
		
		switch (num) {
			case 0:
				System.out.println("You entered zero");
				break;
			case 1:
				System.out.println("You entered one");
				break;
			case 2:
				System.out.println("You entered two");
				break;
			case 3:
				System.out.println("You entered three");
				break;
			case 4:
				System.out.println("You entered four");
				break;
			case 5:
				System.out.println("You entered five");
				break;
			case 6:
				System.out.println("You entered six");
				break;
			case 7:
				System.out.println("You entered seven");
				break;
			case 8:
				System.out.println("You entered eight");
				break;
			case 9:
				System.out.println("You entered nine");
				break;
			default:
				System.out.println("Invalid input. Please enter an integer between 0 and 9.");
		}


	    //System.out.println( "You entered " + num );
	}
}
