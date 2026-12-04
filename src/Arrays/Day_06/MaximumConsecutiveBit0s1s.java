package Arrays.Day_06;

public class MaximumConsecutiveBit0s1s {

	public static void main(String[] args) {
		
	}
	
	public int maxConsecutiveBit(int arr[]) {
		int n = arr.length;
		int res = 1;
		int curr = 1;
		
		for(int i = 1; i < n; i++) {
			if(arr[i] == arr[i-1]) {
				curr++;
			} else {
				curr = 1;
			}
			res = Math.max(res, curr);
		}
		return res;
	}

}
