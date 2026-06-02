package com.club.search;

public class SearchingService {

	//here we use sequntil sarch ye fkt unsorted aani sorted ya doni varti 
	//work karto
	
	public static int SequintialSearch(int[]arr,int searchnum) {
		for(int i=0;i<arr.length;i++) {
			
			if(searchnum==arr[i]) {
				return i;
			}
		}
		return -1;	
	}

	//binary search ha only work as a sorted array
	//ye binary serch non recursive 
	public static int BinarySearchNoRecursive(int[]arr ,int searchnum) {
		
		int low=0;
		int high=arr.length;
		int cnt=0;
		while(low <=high) {
			
			int mid=(low+high)/2;
			System.out.println("low :  "+low+", high :  "+high+", mid : "+mid);
			cnt++;
			if(arr[mid]==searchnum) {
				return mid;
				
			}else if(searchnum>arr[mid]) {
				high=mid-1;
			}else {
				low=mid+1;
			}
				
		
		}
		System.out.println("number of comprison:"+cnt);
		return -1;
	}

	public static int binarySearchRecurssive(int[] arr,int searchnum,int low,int high) {
		System.out.println("binary search called low: "+low+" High: "+high);
		if(low<=high) {
			int mid=(low+high)/2;
			if(arr[mid]==searchnum) {
				
				return mid;
			}else if(searchnum<arr[mid]) {
				return binarySearchRecurssive(arr,searchnum,low,mid-1);
			}else {
				return binarySearchRecurssive(arr,searchnum,mid+1,high);
			}
		}
		return -1;
	}
	

}