package Arrays.Day_06;

import java.util.Arrays;

public class MoveZerosToEnd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]  = {1, 2, 0, 0, 0, 3, 6};
		int n = arr.length;
		moveEnd(arr, n);
		
		System.out.println(Arrays.toString(arr));
	}
	
		public static void moveEnd(int arr[], int n) {
			for(int i = 0; i < n; i++) {
				if(arr[i] == 0) {
					for(int j = i+1; j < n; j++) {
						if(arr[j] != 0) {
							int temp = arr[i];
							arr[i] = arr[j];
							arr[j] = temp;
							break;
						}
					}
				}
			}
		}
}
