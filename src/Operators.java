import java.util.Scanner;
public class Operators {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		// TODO Auto-generated method stub
//		Have the user enter a number, like 22
		System.out.println("Enter a number, like 22");
		try {
			int numorig = sc.nextInt();
		} catch (Exception e) {
			System.out.println("That is not a valid number");
			e.printStackTrace();
		}
		
		int num = numorig;
//		Subtract one from it,  22 – 1 = 21
		num = num - 1;
//		Multiply it with three. (21 x 3 = 63)
		num = num * 3;
//		Add 12 to this number. (63 + 12 = 75)
		num = num + 12;
//		Divide it with three. (75 / 3 = 25)
		num = num / 3;
//		Now add 5 to the above number. (25 + 5 – 30)
		num = num + 5;
//		Subtract the original number from the sum. (30 – 22 = 8)
		num = num - numorig;
//		Print out the solution. It should be 8 no matter what they started with!
		System.out.println("Answer:" + num);

	}

}