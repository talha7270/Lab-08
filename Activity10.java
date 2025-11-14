import java.util.Scanner;
public class Activity10{
	public static void main (String [] args){
	Scanner input = new Scanner (System.in);

	System.out.println("Enter a string:");
	String s1 = input.nextLine();
	System.out.println(s1.charAt(2));
	int lastIndex = s1.length()-1;
	System.out.println(s1.charAt(lastIndex-1));
	System.out.println(s1.substring(0,5));
	System.out.println(s1.substring(0, (s1.length()-2)));
	for (int i = 0 ; i <s1.length(); i+=2 ){
		System.out.print(s1.charAt(i));}
	System.out.println();
	for (int i =1; i < s1.length(); i+=2)
		System.out.print(s1.charAt(i));
	System.out.println();
	for (int i = lastIndex; i >=0; i--)
		System.out.print(s1.charAt(i));
	System.out.println();
	for (int i = lastIndex; i>=0; i-=2)
		System.out.print(s1.charAt(i));
	System.out.println("\n"+s1.length());
}
}