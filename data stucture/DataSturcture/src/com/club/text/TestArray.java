package com.club.text;

import java.util.stream.IntStream;

import com.club.model.Myarray;

public class TestArray {

	public static void main(String[] args) {
		Myarray ob=new Myarray();
		ob.add(24);
		ob.add(05);	
		 ob.add(2);
		 ob.add(34);
		 System.out.println(ob);
	System.out.println("<<<<<<<<<--------->>>>>");
		 ob.add(4, 0);
		 ob.add(3,6);
		 ob.add(5,7);
		 ob.add(123,8);
		 System.out.println(ob);
		 
		 //delete by id
		 ob.deleteByPosition(0);
		 System.out.println("after delete by position in 0 index "+ob);
		 ob.findMaximum();
		int []arr1=ob.exchangeIndexValue();
		IntStream.of(arr1).forEach(e->System.out.println(e));
		
		arr1=ob.reverseArray(true);
		System.out.println("orignmal array"+ob);
		
		 IntStream.of(arr1).forEach(e->System.out.println(e));
		 
	}
}	