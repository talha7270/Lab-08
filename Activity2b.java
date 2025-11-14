import java.util.Scanner;
public class Activity2b{
	public static void main (String [] args){
	Scanner input = new Scanner (System.in);
		int aCode = 0;
		System.out.println("Enter a character: ");
		char ch = input.next().charAt(0);
		aCode= ch;

		if (aCode >= 0 && aCode <128){

			if (aCode>=32 && aCode<127)
				System.out.println("The Unicode code for character \""+ch+"\" is "+aCode);
		}
		else 
				System.out.println("invalid input!");

	}
}