import java.util.Scanner;
public class Activity7{
	public static void main (String [] args){
		Scanner input =new Scanner (System.in);
		System.out.println("Enter a string:");
		String s1 = input.nextLine();
		int count=0;
		s1=s1.toLowerCase();
		for (int i =0 ; i < s1.length(); i++){
			if (s1.charAt(i) == 'f')
				count++;
		}
		
		if (count>1)
			System.out.println(s1.indexOf('f')+" "+s1.lastIndexOf('f'));
		 if (count == 1)
			System.out.println(s1.indexOf('f'));
		
				

	}
}