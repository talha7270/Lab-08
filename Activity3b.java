import java.util.Scanner;
public class Activity3b{
static Scanner input = new Scanner (System.in);

	public static String toBinary(char hex){
		int num = Character.digit(hex ,16);
		int digit;
		String binary ="";
		while (num!=0){
			digit = num%2;
			num=(int)num/2;
			binary = digit + binary;
			}
		return binary;
		}

	public static void main (String [] args){
		char hex = 0;
		System.out.println("Enter a hex digit: ");
		hex = input.next().charAt(0);
		System.out.println("The hex digit "+hex+" in binary is "+toBinary(hex));
}
}