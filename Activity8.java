import java.util.Scanner;
public class Activity8{
	public static void main (String [] args){
		Scanner input =new Scanner (System.in);

		System.out.println("Enter a string:");
		String s1 = input.nextLine();
		String a = s1.substring(0 , s1.indexOf('h'));
		int h = s1.lastIndexOf('h');
		String b = s1.substring(++h);
		System.out.println(a+""+b);
		
	}
}