import java.util.Scanner;
public class Activity9{
	public static void main (String [] args){
		Scanner input = new Scanner(System.in);
		System.out.println("Enter a string: ");
		String s1 = input.nextLine();
		int index1 = s1.indexOf('h');
		int lastIndex = s1.lastIndexOf('h');
		String before = s1.substring(0, ++index1);
                String middle = s1.substring(index1, lastIndex);
                String after = s1.substring(lastIndex);

                middle = middle.replace('h', 'H');

                String s = before + middle + after;
			System.out.println(s);
}
}