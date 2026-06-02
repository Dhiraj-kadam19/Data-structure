package com.club.test;

import java.util.Arrays;


import com.club.sorting.SelectionSortalogorithm;

public class TestSelectionSort {

	public static void main(String[] args) {
		int []arr= {12,32,45,1,3,5,88,99,45};
		
		//System.err.println("find the postion in "+ arr);
		SelectionSortalogorithm.SelectionSort(arr);
         System.out.println(Arrays.toString(arr));
         
         int []arr1= {12,34,55,66,88,22,1,0};
         SelectionSortalogorithm.SelectionSortdesending(arr);
         System.out.println(Arrays.toString( arr));
	}

}
