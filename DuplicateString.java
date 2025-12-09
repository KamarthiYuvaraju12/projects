package programs;

public class DuplicateString {

	public static void main(String[] args) {
		String []str = {"java","oracle","java","python","oracle"};
		int size = str.length;
		for(int i=0;i<size;i++) {
			for(int j=i+1;j<size;j++) {
				if(str[i]==str[j]) {
					System.out.println("Duplicate Element:"+str[i]);
				}
			}
		}

	}

}
