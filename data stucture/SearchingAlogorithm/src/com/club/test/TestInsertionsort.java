package com.club.test;

import java.util.Arrays;

import com.club.sorting.InesertionSortAlgorithm;

public class TestInsertionsort {

	public static void main(String[] args) {
	int []arr={12,34,55,66,77,88,32,121,122,9};
	
		InesertionSortAlgorithm.InerstionSortAssending(arr);
		System.out.println(Arrays.toString( arr));
		
		System.out.println(">>>>>>>>>><desending order array<<<<<<<<<<<<<<<<<");
		    
		
		
		   int []arr1= {32,44,66,777,55,44,33,22,88,99,0};
		   InesertionSortAlgorithm.InsertionSortDesnding(arr1);
			System.out.println(Arrays.toString(arr1));  
	
	}

}
