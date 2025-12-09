package programs;

public class RemoveDuplicateElement {
	public static int removeDuolicate(int arr[]) {
		int rd =0;
		for(int i=0;i<arr.length;i++) {
			if(arr[rd]<arr[i]) 
			{
				rd++;
				arr[rd]=arr[i];
				
			}
		}
		return rd;
		
	}

	public static void main(String[] args) {
		int arr[]= {2,5,6,2,8,9,2};
		System.out.println("Before Remove Element..");
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]+" ");
		}
		System.out.println();
		int rd = removeDuolicate(arr);
		System.out.println("After Remove Element");
		for(int i=0;i<=rd;i++) {
			System.out.print(arr[i]+" ");
		}
	}

}
