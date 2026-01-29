// TO DO: add your implementation and JavaDoc

/**
 * A generic two-dimensional grid backed by a DynamicArray of DynamicArrays.
 * Rows and columns can be added or removed; capacities grow and shrink.
 * @param <T> type of elements stored in each cell
 */
public class DynamicGrid<T> {
	private DynamicArray<DynamicArray<T>> storage;	// underlying storage

	public DynamicGrid(){
		storage = new DynamicArray<>();
	}

	public int getNumRow() {
		return storage.size();
	}

	public int getNumCol() {
		if (storage.size() == 0)
			return 0;
		return storage.get(0).size();
	}

	public T get(int indexRow, int indexCol){
		if (indexRow < 0 || indexRow >= storage.size()
				|| indexCol < 0 || indexCol >= getNumCol())
			throw new IndexOutOfBoundsException("row " + indexRow + " col " + indexCol);
		return storage.get(indexRow).get(indexCol);
	}

	public T set(int indexRow, int indexCol, T value){
		if (indexRow < 0 || indexRow >= storage.size()
				|| indexCol < 0 || indexCol >= getNumCol())
			throw new IndexOutOfBoundsException("row " + indexRow + " col " + indexCol);
		return storage.get(indexRow).set(indexCol, value);
	}

	public boolean addRow(int index, DynamicArray<T> newRow){
		int cols = getNumCol();
		if (storage.size() > 0 && newRow.size() != cols)
			return false;
		if (index < 0 || index > storage.size())
			return false;
		DynamicArray<T> rowCopy = new DynamicArray<>();
		for (int c = 0; c < newRow.size(); c++)
			rowCopy.add(newRow.get(c));
		storage.add(index, rowCopy);
		return true;
	}

	public boolean addCol(int index, DynamicArray<T> newCol){
		int rows = storage.size();
		if (newCol.size() != rows)
			return false;
		if (index < 0 || index > getNumCol())
			return false;
		for (int r = 0; r < rows; r++)
			storage.get(r).add(index, newCol.get(r));
		return true;
	}

	public DynamicArray<T> removeRow(int index){
		if (index < 0 || index >= storage.size())
			throw new IndexOutOfBoundsException("row " + index);
		return storage.remove(index);
	}

	public DynamicArray<T> removeCol(int index){
		int cols = getNumCol();
		if (index < 0 || index >= cols)
			throw new IndexOutOfBoundsException("col " + index);
		DynamicArray<T> removed = new DynamicArray<>();
		for (int r = 0; r < storage.size(); r++)
			removed.add(storage.get(r).remove(index));
		return removed;
	}


	// --------------------------------------------------------
	// example testing code... edit this as much as you want!
	// --------------------------------------------------------


	// Not required, update for your own testing
	@Override
	public String toString(){
		return "dynamic grid";
	}
	
	
	public static void main(String[] args){
		// make some simple grids
		DynamicGrid<String> sgrid = new DynamicGrid<>();
		DynamicArray<String> srow = new DynamicArray<>();
		srow.add("English");
		srow.add("Spanish");
		srow.add("German");
		if (sgrid.getNumRow() == 0 && sgrid.getNumCol() == 0 && sgrid.addRow(0,srow)
			&& sgrid.getNumRow() == 1 && sgrid.getNumCol() == 3){
			System.out.println("Yay 1");
		}
		
		if (sgrid.get(0,0).equals("English") && sgrid.set(0,1,"Espanol").equals("Spanish") 
			&& sgrid.get(0,1).equals("Espanol")) {
			System.out.println("Yay 2");
		}

		// more complicated grids
		DynamicGrid<Integer> igrid = new DynamicGrid<Integer>();
		boolean ok = true;

		for (int i=0; i<3; i++){
			DynamicArray<Integer> irow = new DynamicArray<>();
			irow.add( (i+1) *10);
			ok = ok && igrid.addRow(igrid.getNumRow(),irow);
		}
		if (ok && igrid.getNumRow() == 3 && igrid.getNumCol() == 1 && igrid.get(2,0)==30) {
			System.out.println("Yay 3");
		}
		
		DynamicArray<Integer> icol = new DynamicArray<>();
		icol.add(-10);
		icol.add(-20);
		ok = igrid.addCol(1,icol);
		icol.add(-30);
		if (!ok && igrid.addCol(1,icol) && igrid.getNumRow() == 3 && igrid.getNumCol() == 2){
			System.out.println("Yay 4");		
		}
		
		DynamicArray<Integer> irow = new DynamicArray<>();
		irow.add(5); irow.add(10);
		if (!igrid.addRow(5,irow) && igrid.addRow(0,irow) && igrid.getNumRow() == 4 &&
			igrid.get(0,0) == 5 && igrid.get(3,1) == -30){
			System.out.println("Yay 5");		
		}
		//System.out.println(igrid.toString());
		
		irow = igrid.removeRow(2);
		if (igrid.getNumRow() == 3 && igrid.getNumCol() == 2 && irow.get(0) == 20 &&
			igrid.get(0,1) == 10 && igrid.get(2,0) == 30){
			System.out.println("Yay 6");		
		}		
	
	}	

}