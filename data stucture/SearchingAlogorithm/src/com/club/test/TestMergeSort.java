package com.club.test;

import java.util.Arrays;

import com.club.sorting.MergeSortAlogorithm;

public class TestMergeSort {

	public static void main(String[] args) {
	
	 int []arr= { 12,23,44,55,66,777,88,33,445,7,8,42,2};
	
	  MergeSortAlogorithm.mergeSort(arr, 0, arr.length-1);
	  System.out.println(Arrays.toString( arr));
	}
}
