import java.util.Scanner;
public class Activity2a{
	public static void main (String [] args){
	Scanner input = new Scanner (System.in);
		int aCode = 0;
		System.out.println("Enter an ASCII code: ");
		aCode = input.nextInt();
		char ch = (char)aCode;
		if (aCode >= 0 && aCode <128){

			if (aCode>=32 && aCode<127)
				System.out.println("The character for ASCII code "+aCode+" is \""+ch+"\"");
			else
				System.out.println("The character at ASCII code "+aCode+" is a control character and is unprintable.");
		}
		else 
				System.out.println("invalid input!");
	}
}