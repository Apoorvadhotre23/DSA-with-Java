package Arrays.Day_06;

import java.util.Arrays;

public class LeftRotate {

	public static void main(String[] args) {
		int arr[] = {1,2,3, 4, 5,6};
		int n = arr.length;
		leftRotate(arr, n);
		System.out.println(Arrays.toString(arr));
	}
	
	public static void leftRotate(int arr[], int n) {
		int temp = arr[0];
		for(int i = 1; i < n ; i++) {
			arr[i-1] = arr[i];
		}
		arr[n-1] = temp;
	}
}
