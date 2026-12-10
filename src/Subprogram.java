import java.util.Scanner;
public class Subprogram {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		// TODO Auto-generated method stub
		//Read in two strings
		
		System.out.println("What day is it today?");
		String day = sc.nextLine();
		
		System.out.println("What color is your shirt?");
		String color = sc.nextLine();
		
		//Call the method
		main(args);
		
		//Print the answer
		System.out.print(day);
		System.out.print(color);
	}
	
	//Make a static method that takes in two strings, returns one string
	//Interlace the two strings, so Hello and Goodbye become "HGeololdobye"

}
