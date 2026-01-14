package problems;

//Write a program to check whther a elements exist in the array or not

public class QQ8 {
	
	public static void main(String[] args) {
		
		int[] num = {23,44,22,443,42,56,32};
		
		int search = 22;
		
		for(int i = 0; i < num.length; i++) {
			if(num[i] == search) {
				System.out.println("Found");
				return;
			}
				System.out.println("Not Found");
		
		}
		
		
	}

}
