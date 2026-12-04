package Arrays.Day_06;

public class MaximunDiffrence {

	public static void main(String[] args) {
		//int arr[] = {34, 8, 10, 3, 2, 80, 30, 33, 1};
		int arr[] = {5, 4, 3};
		int res = 0;
		
		for(int i = 0; i < arr.length; i++) {
			
			for(int j = i+1; j < arr.length; j++) {
				if(arr[i] <= arr[j]) {
					res = Math.max(res, j-i);
				}
			}
			
		}
		System.out.println(res);
	}

}
