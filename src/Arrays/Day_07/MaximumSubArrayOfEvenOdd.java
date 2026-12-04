package Arrays.Day_07;

public class MaximumSubArrayOfEvenOdd {

	public static void main(String[] args) {
		
	}
	
	public int maximumsubArrayofEvenOdd(int arr[]) {
		int res = 1;
		int curr = 1;
		
		for(int i = 1; i < arr.length; i++) {
			if((arr[i]% 2 == 0 && arr[i-1] % 2 != 0) || (arr[i]% 2 != 0 && arr[i-1] % 2 == 0)) {
				
			}
		}
		
		return 0;
	}
}
