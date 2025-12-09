package programs;

public class Characters {

	public static void main(String[] args) {
		String str = "a2k3j2";
		for(int i=0;i<str.length();i++) {
			
			if(Character.isAlphabetic(str.charAt(i))) {
				System.out.print(str.charAt(i));
			}else {
				int x = Character.getNumericValue(str.charAt(i));
				for(int j=0;j<x;j++) {
					System.out.print(str.charAt(i-1));
				}
			}
			
			
		}
		

	}

}
