import java.util.Scanner;
public class Activity6{
	
	public static void main (String [] args){
		Scanner input =new Scanner (System.in);
		String s1 ="";
		String s2 ="";
		System.out.println("Enter two words separated by a space");
		s1 = input.next();
		s2 = input.next();

		System.out.println("Correct answer: "+s2+" "+s1);
}
}