package com.club.test;

import java.util.Arrays;

import com.club.sorting.CountingSortAlogorithm;

public class TestCountingSort {

	public static void main(String[] args) {
		int []arr= {12,23,44,112,44,55,77,88,99,887,77};
       int []arr1= CountingSortAlogorithm.CountSort(arr);
         System.out.println(Arrays.toString( arr1));
	}

}
