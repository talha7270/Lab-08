import java.util.Scanner;
public class Activity3a{
	public static char getHexValue(int x){
		char hex='0';
		switch(x){
			case 10 : hex = 'A' ;break;
			case 11 : hex = 'B' ;break;
			case 12 : hex = 'C' ;break;
			case 13 : hex = 'D' ;break;
			case 14 : hex = 'E' ;break;
			case 15 : hex = 'F' ;break;
			}	
			return hex;
}	
	public static void main (String [] args){		
	Scanner input = new Scanner (System.in);
		System.out.println("Enter a decimal number (0-15)");
		int dec = input.nextInt();
		if (dec >= 0 && dec <=9)
			System.out.println("The hex value is "+dec);
		else if (dec >=10 && dec <=15)
			System.out.println("The hex value is "+getHexValue(dec));
		else 
			System.out.println("invalid input");
		input.close();

	}
}
		