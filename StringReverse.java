package programs;
import java.util.Scanner;

public class StringReverse {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the String");
		String str = sc.next();
		//String str = "Racecar";
		String rev = "";
		for(int i=str.length()-1;i>=0;i--) {
			rev = rev+str.charAt(i);
		}
		if(str.equalsIgnoreCase(rev)) {
			System.out.println("Is Palindrome String");
		}else {
			System.out.println("Is Not Palindrome String");
		}
	}
	
	

}
