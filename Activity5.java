import java.util.Scanner;
public class Activity5{
static Scanner input = new Scanner (System.in);
	public static boolean palindrome(String s1){
		String s2 ="";
		for (int i=(s1.length()-1) ; i >=0 ; i--){
			s2 += s1.charAt(i);}
			return s2.equalsIgnoreCase(s1);

	}


	public static void main (String [] args){

		String s1="";
		System.out.println("Enter a string:");
		s1 = input.nextLine();
		
		if (palindrome(s1))
			System.out.println(s1+" is a palindrome. ");
		else if (!palindrome(s1))
			 System.out.println(s1+" is not a palindrome. ");
		else 
			System.out.println("invalid string input ");
}

}