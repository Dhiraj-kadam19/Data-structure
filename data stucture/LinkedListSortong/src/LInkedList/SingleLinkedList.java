package LInkedList;

public class SingleLinkedList {

	Node head; // Head node of the linked list

	// Inner class to represent a Node
	class Node {
		int data;     // Data stored in node
		Node next;    // Reference to next node

		Node(int val){
			data = val;
			next = null;
		}
	}

	// Constructor → initialize empty list
	public SingleLinkedList() {
		head = null;
	}
	
	// Add node at the end of the list
	public void addNode(int val) {
		Node newNode = new Node(val);

		// If list is empty → new node becomes head
		if(head == null) {
			head = newNode;
		} else {
			Node temp = head;

			// Traverse till last node
			while(temp.next != null) {
				temp = temp.next;
			}

			// Attach new node at the end
			temp.next = newNode;
		}
	}

	// Delete node by position (1-based index)
	public void deleteByPosition(int pos) {

		if(head == null) {
			System.out.println("list is empty");
		} else {

			Node temp = head;

			// If deleting first node
			if(pos == 1) {
				head = head.next;
				temp.next = null;

			} else {
				Node prev = null;

				// Traverse to the desired position
				for(int i = 1; temp != null && i <= pos - 1; i++) {
					prev = temp;
					temp = temp.next;
				}

				// If position is valid
				if(temp != null) {
					prev.next = temp.next;
					temp.next = null;
				} else {
					System.out.println("position is beyond the limit");
				}
			}
		}
	}

	// Add node at a specific position
	public void addByPosition(int val, int pos) {

		Node newNode = new Node(val);

		// Insert at beginning
		if(pos == 1) {
			newNode.next = head;
			head = newNode;

		} else {
			Node temp = head;

			// Traverse to (pos-1) node
			for(int i = 1; temp != null && i <= pos - 2; i++) {
				temp = temp.next;
			}

			if(temp != null) {
				newNode.next = temp.next;
				temp.next = newNode;
			} else {
				System.out.println("Cannot add, position is out of scope");
			}
		}
	}

	// Add node after a specific value
	public void addAfterNum(int val, int num) {

		if(head == null) { 
			System.out.println("list is empty");

		} else {
			Node temp = head;
			Node newNode = new Node(val);

			// Find the node with given value
			while(temp != null && temp.data != num) {
				temp = temp.next;
			}

			// If found → insert after it
			if(temp != null) {
				newNode.next = temp.next;
				temp.next = newNode;
			} else {
				System.out.println(num + "not found");
			}
		}
	}

	// Delete node by value
	public void deleteByValue(int val) {

		if(head == null) {
			System.out.println("list is empty");
			return;
		}

		Node temp = head;

		// If value is at head
		if(head.data == val) {
			head = head.next;
			temp.next = null;

		} else {
			Node prev = null;

			// Search for the value
			while(temp != null && temp.data != val) {
				prev = temp;
				temp = temp.next;
			}

			// If found → delete it
			if(temp != null) {
				prev.next = temp.next;
				temp.next = null;
			} else {
				System.out.println(val + " not found");
			}
		}
	}

	// Display all elements
	public void displayData() {

		if(head == null) {
			System.out.println("list is empty");
		} else {
			Node temp = head;

			// Traverse and print
			while(temp != null) {
				System.out.print(temp.data + " ----> ");
				temp = temp.next;
			}

			System.out.println("null");
		}
	}
}