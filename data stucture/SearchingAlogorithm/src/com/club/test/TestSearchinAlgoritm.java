package com.club.test;

import java.util.Arrays;

import com.club.search.SearchingService;

public class TestSearchinAlgoritm {

	public static void main(String[] args) {

		int []arr= {10,12,43,45,66,77,};
		int pos = SearchingService.SequintialSearch (arr,43);
		//System.out.println("arry prin:"+arr);
		System.out.println("array : " + Arrays.toString(arr));
		if(pos!=-1) {
			System.out.println("number at found the position:=="+pos);
		}else {
			System.out.println("number not found at the postion");
		
		}

		int []arr1= {11,12,13,14,15,16,17,18,19};
		 pos=SearchingService.BinarySearchNoRecursive(arr1, 15);
	      if(pos!=-1) {
	    	  
	    	  System.out.println("position number found it:"+pos);
	      }else {
	    	  
	    	  System.out.println("not found");
	      }

//	int[]arr2= {12,43,22,33,44,55,22,33,6,5,4,3,2};
	    pos=SearchingService.binarySearchRecurssive(arr1, 14, 0, 9);
	
	    		if(pos!=-1) {
	    			System.out.println("position found");
	    		}else {
	    			System.out.println("not found");
	    		}
	
	}
	
	

}
