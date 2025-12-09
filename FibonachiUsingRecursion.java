package programs;

public class FibonachiUsingRecursion {
	
	public static int factorial(int num) {
		if(num==0) {
			return 1;
		}else {
			return num*factorial(num-1);
		}
		
	}
	
	public static void main(String[]args) {
		int num = 10;
		int x = factorial(num);
		System.out.println("factorial:"+x);
		
	}
}