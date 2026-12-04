package Arrays.Day_07;

public class MaximumSubArraySum {

	public static void main(String[] args) {
		//int arr[] = {-2, -3, 4, -1, -2, 1, 5, -3};
		//int arr [] = {1, 2, -2, 4};
		
		int arr[] = {1, -2, 3, -1, 2};
		
		int n = arr.length;
		int res = 0;
		
		for(int i = 0; i < n; i++) {
			
			int curr = 0;
			
			for(int j = i; j < n; j++) {
				curr = curr + arr[j];
				res = Math.max(res, curr);
			}
		}
		System.out.println(res);
	}

}
