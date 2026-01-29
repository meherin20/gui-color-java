// TO DO: add your implementation and JavaDocs

/**
 * A generic resizable list backed by an array.
 * Grows by doubling when full; shrinks by half when size drops below capacity/3.
 * @param <T> type of elements stored
 */
public class DynamicArray<T> {

	private static final int INITCAP = 2;	// default initial capacity / minimum capacity
	private T[] storage;	// underlying array
	private int n;	// number of elements currently in the list

	@SuppressWarnings("unchecked")
	public DynamicArray(){
		storage = (T[]) new Object[INITCAP];
		n = 0;
	}

	@SuppressWarnings("unchecked")
	public DynamicArray(int initCapacity){
		if (initCapacity < 1)
			throw new IllegalArgumentException("initCapacity must be >= 1");
		storage = (T[]) new Object[initCapacity];
		n = 0;
	}

	public int size() {
		return n;
	}

	public int capacity() {
		return storage.length;
	}

	public T set(int index, T value){
		if (index < 0 || index >= n)
			throw new IndexOutOfBoundsException("index " + index);
		T old = storage[index];
		storage[index] = value;
		return old;
	}

	public T get(int index){
		if (index < 0 || index >= n)
			throw new IndexOutOfBoundsException("index " + index);
		return storage[index];
	}

	@SuppressWarnings("unchecked")
	public boolean add(T value){
		if (n >= storage.length) {
			T[] bigger = (T[]) new Object[storage.length * 2];
			for (int i = 0; i < n; i++)
				bigger[i] = storage[i];
			storage = bigger;
		}
		storage[n] = value;
		n++;
		return true;
	}

	@SuppressWarnings("unchecked")
	public void add(int index, T value){
		if (index < 0 || index > n)
			throw new IndexOutOfBoundsException("index " + index);
		if (n >= storage.length) {
			T[] bigger = (T[]) new Object[storage.length * 2];
			for (int i = 0; i < n; i++)
				bigger[i] = storage[i];
			storage = bigger;
		}
		for (int i = n; i > index; i--)
			storage[i] = storage[i - 1];
		storage[index] = value;
		n++;
	}

	@SuppressWarnings("unchecked")
	public T remove(int index){
		if (index < 0 || index >= n)
			throw new IndexOutOfBoundsException("index " + index);
		T removed = storage[index];
		for (int i = index; i < n - 1; i++)
			storage[i] = storage[i + 1];
		storage[n - 1] = null;
		n--;
		if (storage.length > INITCAP && n < storage.length / 3) {
			int newCap = Math.max(INITCAP, storage.length / 2);
			T[] smaller = (T[]) new Object[newCap];
			for (int i = 0; i < n; i++)
				smaller[i] = storage[i];
			storage = smaller;
		}
		return removed;
	}  
	
	
	// --------------------------------------------------------
	// example testing code... edit this as much as you want!
	// --------------------------------------------------------


	// Not required, update for your own testing
	@Override
	public String toString(){
		// return string representation of DynamicArray
		// update if you want to include more information 
		return "DynamicArray with size "+size()+", capacity "+capacity();
		
  	}
  	
	public static void main (String args[]){
		// new list?
		DynamicArray<Integer> ida = new DynamicArray<>();
		if ((ida.size() == 0) && (ida.capacity() == 2)){
			System.out.println("Yay 1");
		}

		// adding to the list?
		boolean ok = true;
		for (int i=0; i<3;i++)
			ok = ok && ida.add(i*5);
		
		if (ok && ida.size()==3 && ida.get(2) == 10 && ida.capacity() == 4 ){
			System.out.println("Yay 2");
		}
		
		ida.add(1,-10);
		ida.add(4,100);
		if (ida.set(1,-20)==-10 && ida.get(2) == 5 && ida.size() == 5 
			&& ida.capacity() == 8 ){
			System.out.println("Yay 3");
		}
		
		// removing from the list?
		if (ida.remove(0) == 0 && ida.remove(0) == -20 && ida.remove(2) == 100 
			&& ida.size() == 2 && ida.capacity() == 4 ){
			System.out.println("Yay 4");
		}
		
		// remember to tests more things...
	}

}