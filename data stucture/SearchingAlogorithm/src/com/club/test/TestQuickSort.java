package com.club.test;

import java.util.Arrays;

import com.club.sorting.QuickSortAlgorithm;

public class TestQuickSort {

	public static void main(String[] args) {
		int []arr= {12,43,34,54,45,65,56,76,67};
			QuickSortAlgorithm.QuickSort(arr, 0, arr.length-1);
	       
			System.err.println(Arrays.toString( arr));
	
	
	}

}
