package Arrays.Day_07;

import java.util.Arrays;

public class RightRotateArrayByDElement {

	public static void main(String[] args) {
		int arr[] = {10, 20, 30, 40, 50};
		int n = arr.length;
		int d = 2;
		
		
		System.out.println(Arrays.toString(arr));
		
		// reversing entire arr
		reverse(arr, 0, n-1);
		
		// reverse d elements
		reverse(arr, 0, d-1);
		
		// reverse the remaining elements
		reverse(arr, d, n-1);
		
		System.out.println(Arrays.toString(arr));

	}
	
	public static void reverse(int arr[], int i , int j) {
		while(i < j) {
		int temp = arr[i];
		arr[i] = arr[j];
		arr[j] = temp;
		i++;
		j--;
		}
	}

}
