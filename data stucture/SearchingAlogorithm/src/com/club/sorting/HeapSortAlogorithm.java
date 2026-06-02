package com.club.sorting;

import java.util.Arrays;

public class HeapSortAlogorithm {

	public static void heapsort(int[]arr){
		// Step 1: Convert the array into a Max Heap
				// Start from last non-leaf node and heapify each node
				for(int i = (arr.length / 2) - 1; i >= 0; i--){
					heapify(arr, arr.length, i);
				}

				// Step 2: Extract elements one by one from heap
				int n = arr.length;
				for(int i = n - 1; i >= 0; i--) {

					// Move current root (largest element) to the end
					int temp = arr[i];
					arr[i] = arr[0];
					arr[0] = temp;

					// Call heapify on the reduced heap
					heapify(arr, i, 0);
				}
			}

			private static void heapify(int[] arr, int n, int i) {

				// Assume current index i is the largest
				int largest = i;

				// Calculate left and right child indices
				int left = 2 * i + 1;
				int right = 2 * i + 2;

				// If left child exists and is greater than parent
				if(left < n && arr[left] > arr[largest]) {
					largest = left;
				}

				// If right child exists and is greater than current largest
				if(right < n && arr[right] > arr[largest]) {
					largest = right;
				}

				// If largest is not the parent node
				if(largest != i) {

					// Swap parent with largest child
					int temp = arr[i];
					arr[i] = arr[largest];
					arr[largest] = temp;

					// Recursively heapify the affected subtree
					heapify(arr, n, largest);
				}

				// Debug output to track changes
				System.out.println("HeapSortAlogorithm.heapify()");
				System.out.println(Arrays.toString(arr));
				System.out.println("------->>>>>>>>>>>---------------->>>>>>>>>>");
			}
		}