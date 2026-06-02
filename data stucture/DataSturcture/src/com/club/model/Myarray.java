package com.club.model;

import java.util.Arrays;

public class Myarray {

    private int[] arr;
    private int count;

    // Default constructor
    public Myarray() {
        arr = new int[10];
        count = 0;
    }

    // Parameterized constructor
    public Myarray(int size) {
        arr = new int[size];
        count = 0;
    }

    // Constructor with array
    public Myarray(int[] arr, int count) {
        this.arr = arr;
        this.count = count;
    }

    // Getter methods
    public int getCapacity() {
        return arr.length;
    }

    public int getCount() {
        return count;
    }

    // Add at end
    public boolean add(int x) {
        if (count < arr.length) {
            arr[count] = x;
            count++;
            return true;
        }
        return false;
    }

    // Insert at position
    public boolean add(int x, int pos) {
        if (count < arr.length && pos >= 0 && pos <= count) {

            for (int i = count; i > pos; i--) {
                arr[i] = arr[i - 1];
            }

            arr[pos] = x;
            count++;
            return true;
        }
        return false;
    }

    // Search by value
    public int searchByValue(int val) {
        for (int i = 0; i < count; i++) {
            if (arr[i] == val) {
                return i;
            }
        }
        return -1;
    }

    // Delete by position
    public boolean deleteByPosition(int pos) {
        if (pos >= 0 && pos < count) {

            for (int i = pos + 1; i < count; i++) {
                arr[i - 1] = arr[i];
            }

            count--;
            return true;
        }
        return false;
    }

    // Delete by value
    public int deleteByValue(int value) {
        int pos = searchByValue(value);

        if (pos != -1) {
            boolean flag = deleteByPosition(pos);
            if (flag) {
                return pos;
            }
        }
        return -1;
    }

    // Rotate array
    public void rotateArray(boolean flag, int num) {

        if (count == 0) return;

        num = num % count;

        if (flag) {
            // Right rotation
            for (int j = 0; j < num; j++) {
                int temp = arr[count - 1];
                for (int i = count - 1; i > 0; i--) {
                    arr[i] = arr[i - 1];
                }
                arr[0] = temp;
            }
        } else {
            // Left rotation
            for (int j = 0; j < num; j++) {
                int temp = arr[0];
                for (int i = 0; i < count - 1; i++) {
                    arr[i] = arr[i + 1];
                }
                arr[count - 1] = temp;
            }
        }
    }

    // Reverse array
    public int[] reverseArray(boolean flag) {

        if (flag) {
            int i = 0, j = count - 1;
            while (i < j) {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                i++;
                j--;
            }
            return arr;
        } else {
            int[] arr1 = new int[count];
            int j = 0;
            for (int i = count - 1; i >= 0; i--) {
                arr1[j++] = arr[i];
            }
            return arr1;
        }
    }

    // Find maximum
    public int findMaximum() {
        if (count == 0) return -1;

        int max = arr[0];
        for (int i = 1; i < count; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }

    // Exchange index-value
    public int[] exchangeIndexValue() {
        int maximum = findMaximum();

        int[] arr1 = new int[maximum + 1];

        for (int i = 0; i <= maximum; i++) {
            arr1[i] = -1;
        }

        for (int i = 0; i < count; i++) {
            arr1[arr[i]] = i;
        }

        return arr1;
    }

	@Override
	public String toString() {
		return "Myarray [arr=" + Arrays.toString(arr) + ", count=" + count + "]";
	}
}