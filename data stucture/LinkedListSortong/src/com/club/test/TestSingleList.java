package com.club.test;

import LInkedList.SingleLinkedList;

public class TestSingleList {

	public static void main(String[] args) {
		SingleLinkedList ob=new SingleLinkedList();
		ob.addNode(10);
        ob.addNode(20);
        ob.addNode(30);
        ob.addNode(50);
        ob.addNode(55);
        ob.addNode(66);
        ob.addNode(50);
        ob.addNode(45);
        ob.addNode(36);
        ob.addNode(58);
        ob.addNode(54);
        ob.addNode(6);
        ob.displayData();
        
        
        System.out.println("delete by position ");
        
		ob.deleteByPosition(2);
		ob.displayData();
		
		
		System.out.println("add after number");
		System.out.println("");
		ob.addAfterNum(47, 9);
		ob.displayData();
		
		System.out.println("delete by value");
		ob.deleteByValue(66);
		ob.displayData();
	
	
	
	}

}
