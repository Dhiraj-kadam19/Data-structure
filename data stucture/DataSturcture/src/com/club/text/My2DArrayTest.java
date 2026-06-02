package com.club.text;


import com.club.my2darray.My2DArray;

public class My2DArrayTest {

	public static void main(String[] args) {
		
		My2DArray ob1= new My2DArray();
		ob1.Acceptdata();
		System.out.println(">>>>>>>>>><<<<<<<<<<");
		ob1.DisplayDta();
		
//	    System.out.println(ob1.isIdentity());
//	    System.out.println(ob1.isSymmetric());
		System.out.println(">>>>>>>>>><<<<<<<<<<");
	    ob1.columnRotate(true,2);
	    ob1.DisplayDta();
		
	    System.out.println(">>>>>>>>>><<<<<<<<<<");
	    
	    ob1.rowRotate(true, 3);
		ob1.DisplayDta();
		System.out.println(">>>>>>>>>><<<<<<<<<<");
        ob1.Findcolumnwisesum();
        ob1.FindRowWisesum();
	}

}
