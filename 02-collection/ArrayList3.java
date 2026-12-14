package practice3;

import java.util.Arrays;

public class ArrayList3<T> {

    private Object[] arr = new Object[5];    // private: no outside access
    private int size = 0;                    // clearer name than pointer

    public void add(T value) {
        if (size == arr.length) {            // full? grow first
            arr = Arrays.copyOf(arr, arr.length + arr.length / 2);
        }
        arr[size++] = value;                 // written only once
    }

    public int size() {
        return size;
    }

    @Override
    public String toString() {
        StringBuilder s = new StringBuilder("[");
        for (int i = 0; i < size; i++) {
            if (i > 0) s.append(",");
            s.append(arr[i]);
        }
        return s.append("]").toString();
    }
    
    public T get(int index) {
    	

    	if(index<0 || index>=this.size) {
    		throw new ArrayIndexOutOfBoundsException("index out of bound");
    	}
    	
    	return (T)this.arr[index];
    }
    
    public void remove(int index) {
    	
    	if(index<0 || index>=this.size) {
    		throw new ArrayIndexOutOfBoundsException("index out of bound");
    	}
    	
    	for(int i = index; i<size-1; i++) {
    		
    		this.arr[i] = this.arr[i+1];
    	}
    	
    	this.arr[size-1] = null;
    	
    	this.size--;
    }
    
    public T set(int index,T value) {
    	
    	if(index<0 || index>=this.size) {
    		throw new ArrayIndexOutOfBoundsException("index out of bound");
    	}
    	 
    	T previousValue = (T)this.arr[index];
    	
    	this.arr[index] = value;
    	
    	return previousValue;
    }
} 