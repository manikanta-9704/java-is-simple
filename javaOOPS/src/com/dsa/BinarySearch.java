package com.dsa;

import java.util.Arrays;
//instead bruteforse it divides the array if target greater then mid same will repeat at right side array
//if target is less than mid will repeat at lift array

public class BinarySearch {
	static int binarySearch(int[] arr,int low,int high,int target) {
		int result=0;
		while(low<=high) {
			System.out.println(low+" "+high);
			int mid=low+(high-low)/2;//operator precedence -->0 6      4 6   4 4
			System.out.println(mid);
		if(target==arr[mid]) {
			System.out.println("target found at: "+mid);
			return result=mid;
		}
		else if(target<arr[mid]) {
			high=mid-1;
		
		}else {
			low=mid+1;
		}
		
		
	}
		return -1;
	}
	public static void main(String[] args) {
		int[] arr= {1,2,3,34};
		Arrays.sort(arr);
		for(int n:arr) {
		System.out.print(" "+n);
		}
		System.out.println();
		int target=3;
		int low=0;
		int high=arr.length-1;
		int result=binarySearch(arr,low,high,target);
		System.out.println(result);

	}

}
