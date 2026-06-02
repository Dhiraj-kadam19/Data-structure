package com.club.test;

import java.util.Arrays;

import com.club.sorting.HeapSortAlogorithm;

public class TestHeapSort {

	public static void main(String[] args) {
		
		int []arr= {10,12,34,54,66,77,88,9,5,4,3,4};
          HeapSortAlogorithm.heapsort(arr);
	   System.out.println(Arrays.toString( arr));
	}

}
