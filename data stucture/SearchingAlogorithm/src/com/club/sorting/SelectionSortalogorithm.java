package com.club.sorting;

public class SelectionSortalogorithm {  

public static void SelectionSort(int []arr) {
	for (int i=0;i<arr.length;i++) {
		//eth aapn aarey madhala min position shodanysathi find min vaprl
		
		int minpos=findNmin(arr,i);
		//jr aaplay eth ha min position behla tar to aapn swap karto
		int temp=arr[i];
		arr[i]=arr[minpos];
		arr[minpos]=temp;
		
	}
}
private static int findNmin(int[] arr, int start) {
	// aata eth aapn findmin method lihu shkto 
	
	//here find dtsrt pos
	int minpos=start;
	//here we aloso start the postion in min stsrt
	for(int i=start;i<arr.length;i++) {
		//jar array madhil element min asel tar return kara aashi condition dili aahe aapn 
		
		if(arr[i]<arr[minpos]) {
			minpos=i;
	}
}
	return minpos;
 
	
	
} 
// this method must be in the desending order  it mens the use of max

public static void SelectionSortdesending(int[]arr) {
	for(int i=0;i<arr.length;i++) {
		int maxpos=FindNmax(arr,i);
		//swap the number 
		int temp=arr[i];
		arr[i]=arr[maxpos];
		arr[maxpos]=temp;
	}
}
private static int FindNmax(int[] arr, int end) {
	 int maxpos=end;
	for(int i=end;i<arr.length;i++) {
		if(arr[i]>arr[maxpos]) {
			maxpos=i;
		}
	}
	
	return maxpos;
}

}
