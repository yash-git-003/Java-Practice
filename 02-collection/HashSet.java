package practice3;

import java.util.Objects;

public class HashSet<E> {

	private Node<E>[] bucket ;
	private int size = 0;
	private int capacity;
	
	class Node<T>{
		
		T data;
		
		Node<T> next;
		
		Node(T data){
			this.data = data;
		}
	}
	
	HashSet(){
		
		this.capacity = 10;
		this.bucket = (Node<E>[]) new Node[capacity];
	}
	
	private int indexFor(E data) {
		if(data == null) {
			return 0;
		}
		
		return Math.floorMod(data.hashCode(), this.capacity);
	}
	
	public boolean add(E data) {

	    int index = this.indexFor(data);

	    Node<E> current = this.bucket[index];

	    while (current != null) {

	        if (Objects.equals(current.data, data)) {
	            return false;
	        }

	        current = current.next;
	    }

	    Node<E> newNode = new Node<E>(data);

	    newNode.next = this.bucket[index];
	    this.bucket[index] = newNode;

	    this.size++;

	    return true;
	}
	
	public boolean contains(E data) {
		int index = this.indexFor(data);
		Node<E> current = this.bucket[index];
		
		while(current != null) {
			if (Objects.equals(current.data, data)) {
			    return true;
			}
			current = current.next;
		}
		return false;
	}
	
	@Override
	public String toString() {
	    StringBuilder result = new StringBuilder("[");

	    for (int i = 0; i < bucket.length; i++) {
	        Node<E> current = bucket[i];

	        while (current != null) {
	            if (result.length() > 1) {   
	                result.append(", ");
	            }
	            result.append(current.data);
	            current = current.next;
	        }
	    }

	    return result.append("]").toString();
	}
	
	public boolean remove(E data) {
	    int index = indexFor(data);
	    Node<E> current = bucket[index];
	    Node<E> previous = null;

	    while (current != null) {
	        if (Objects.equals(current.data, data)) {   
	            if (previous == null) {
	                bucket[index] = current.next;      
	            } else {
	                previous.next = current.next;      
	            }
	            size--;
	            return true;
	        }
	        previous = current;                        
	        current = current.next;
	    }

	    return false;                                     
	}
}
