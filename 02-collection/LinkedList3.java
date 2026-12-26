package practice3;

import java.util.Objects;

public class LinkedList3<T> {

    private Node head;
    private Node tail;
    private int size;

    class Node {
        Node next;
        T data;

        Node(T data) {
            this.data = data;
        }
    }

    public boolean add(T data) {
    	
        Node n = new Node(data);

        if (head == null) {
            head = n;
        } else {
            tail.next = n;
        }

        tail = n;
        size++;
        return true;
    }

    public int size() {
        return size;
    }
    
    @Override
    public String toString() {
    	
        StringBuilder result = new StringBuilder("[");
        Node pointer = head;

        while (pointer != null) {
            result.append(pointer.data);
            if (pointer.next != null) {
                result.append(", ");
            }
            pointer = pointer.next;
        }

        return result.append("]").toString();
    }
    
    public T get(int index) {
    	
    	if(index>=size || index<0) {
    		throw new IndexOutOfBoundsException("index is out of bound");
    	}
    	
    	T result = null;
    	Node pointer = this.head;
    	
    	for(int i = 0; i<=index; i++) {
    		
    		result = pointer.data;
    		pointer = pointer.next;
    	}
    	
    	return result;
    }
    
    public T remove(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }

        Node previous = null;
        Node pointer = head;

        for (int i = 0; i < index; i++) {
            previous = pointer;
            pointer = pointer.next;
        }

        if (previous == null) {
            head = pointer.next;          
        } else {
            previous.next = pointer.next;
        }

        if (pointer == tail) {
            tail = previous;              
        }

        size--;
        return pointer.data;
    }
    
    public int indexOf(T data) {
    	
    	int index = 0;
    	Node pointer = this.head;
    	
    	while(pointer != null) {
    		
    		if(Objects.equals(data, pointer.data)) {
    			return index;
    		}
    		pointer = pointer.next;
    		index++;
    	}
    	
    	return -1;
    }
    
    public void add(int index,T data) {
    	
    	if(index>size || index<0) {
    		throw new IndexOutOfBoundsException("index is out of bound");
    	}
    	
    	Node n = new Node(data);
    	
    	if(index == 0) {
    		n.next = this.head;
    		head = n;
    		size++;
    		return;
    	}else if(index == size) {
    		this.tail.next = n;
    		this.tail = n;
    		size++;
    		return;
    	}
    	
    	Node pointer = this.head;
    	Node previous = null;
    	
    	for(int i = 0; i<index; i++) {
    		previous = pointer;
    		pointer = pointer.next;
    	}
    	
    	previous.next = n;
    	n.next = pointer;
    	size++;
    }
    
    public void reverse() {
        Node previous = null;
        Node current = head;
        tail = head;                    

        while (current != null) {
            Node next = current.next;   
            current.next = previous;    
            previous = current;         
            current = next;
        }

        head = previous;
    }
}