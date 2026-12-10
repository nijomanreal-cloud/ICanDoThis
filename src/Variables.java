import java.util.Scanner;
public class Variables {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		// TODO Auto-generated method stub
		
		//Read in 1 integer
		
		int num = 3;
		
		//Read in 1 double
		
		double num2 = 1.00;
		
		//Read in 1 String
		
		System.out.println("What is your name?");
		String name = sc.nextLine();
	
		//Convert the double to an integer, save it in a new variable
		
		int num3 = (int) num2;
		
		//Switch the two integer values
		
		int replace = num;
		num = num3;
		num3 = replace;
		
		//Change the String to uppercase

		String upperText = name.toUpperCase();
		System.out.println(upperText);
		//Print out the first three characters of the string, a new line, and then the rest of the string
		
		

	}

}
