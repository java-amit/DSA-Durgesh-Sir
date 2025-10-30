package week1;

public class Complexity_2 {
	
	
	//time complexity:  O(n)  linear 
	static void linearTime() {
		int array[] = {1,2,3,4,5};
	}
	
	//time complexity:  O(1)  constant 
	static void constantTime() {
		int array[] = {1,2,3,4};
		
		System.out.println(array[0]);
		
	}
	
	public static void main(String[] args) {
		constantTime();
	}
}
