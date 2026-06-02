package com.club.sorting;

import java.util.Arrays;

public class InesertionSortAlgorithm {
	
	public static void InerstionSortAssending(int []arr) {
		for (int i=0;i<arr.length;i++) {
			
			//find the position of i where the array number is sort first position 
			int j=i-1;
			
			//take any random key in the array jo bhi lees ho o
			int key=arr[i];
			//here  jha jar less than or equil aasl tar  
			while((j>=0) &&(arr[j]>key)) {
				
				arr[j+1]=arr[j];
				j--;
			}
			arr[j+1]=key;
			//System.err.println(Arrays.toString( arr));
		}
	}


	
	//Assending order arry 	
	
	public static void InsertionSortDesnding(int[] arr) {
		for(int i=1;i<arr.length;i++) {
			int j=i-1;
			int key=arr[i];
			while((j>=0) && (arr[j]<key)) {
				arr[j+1]=arr[j];
				j--;
			}
			 
			arr[j+1]=key;
			//System.err.println(Arrays.toString(arr));
		}
		 
		
		
	}


}


