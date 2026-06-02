package com.club.test;

import java.util.stream.IntStream;

import com.club.sorting.BubbleSorting;

public class TestSortingBubble {

	public static void main(String[] args) {
		int []arr= {12,13,34,44,32,45,55,43,21,21,34};
		 BubbleSorting.BubbleSortAsending(arr);
		//BubbleSorting.bubbleSortDescending(arr);
//		BubbleSorting.improvedbubbleSort(arr);
		IntStream.of(arr).forEach(n->System.out.println(n)); 
		
	}

}
 