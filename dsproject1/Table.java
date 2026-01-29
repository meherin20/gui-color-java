// TO DO: add your implementation and JavaDoc

/**
 * A generic two-dimensional table with row headers, column headers, and cells
 * computed by a Combiner: cell[r][c] = op.combine(rowHead[r], colHead[c]).
 * @param <RowT> type of row header values
 * @param <ColT> type of column header values
 * @param <CellT> type of cell values
 * @param <OpT> type of combiner (RowT, ColT) -> CellT
 */
public class Table<RowT, ColT, CellT, OpT extends Combiner<RowT, ColT, CellT>> {

	private DynamicArray<RowT> rowHead; // rowHead as a list of RowT values
	private DynamicArray<ColT> colHead; // colHead as a list of ColT values
	private DynamicGrid<CellT> board; // a 2-D grid of CellT values determined by rowHead, colHead, and op
	private OpT op; // op that defines a function f: f(RowT,ColT)-> CellT

	public Table(OpT op) {
		rowHead = new DynamicArray<>();
		colHead = new DynamicArray<>();
		board = new DynamicGrid<>();
		this.op = op;
	}

	public int getSizeRow() {
		return board.getNumRow();
	}

	public int getSizeCol() {
		return board.getNumCol();
	}

	public RowT getRowHead(int r) {
		if (r < 0 || r >= rowHead.size())
			throw new IndexOutOfBoundsException("row " + r);
		return rowHead.get(r);
	}

	public ColT getColHead(int c) {
		if (c < 0 || c >= colHead.size())
			throw new IndexOutOfBoundsException("col " + c);
		return colHead.get(c);
	}

	public CellT getCell(int r, int c) {
		if (r < 0 || r >= board.getNumRow() || c < 0 || c >= board.getNumCol())
			throw new IndexOutOfBoundsException("row " + r + " col " + c);
		return board.get(r, c);
	}

	public void setOp(OpT op) {
		this.op = op;
		for (int r = 0; r < board.getNumRow(); r++)
			for (int c = 0; c < board.getNumCol(); c++)
				board.set(r, c, op.combine(rowHead.get(r), colHead.get(c)));
	}

	public boolean addRow(int i, RowT v) {
		if (i < 0 || i > rowHead.size())
			return false;
		rowHead.add(i, v);
		DynamicArray<CellT> newRow = new DynamicArray<>();
		for (int c = 0; c < colHead.size(); c++)
			newRow.add(op.combine(v, colHead.get(c)));
		board.addRow(i, newRow);
		return true;
	}

	public boolean addCol(int i, ColT v) {
		if (i < 0 || i > colHead.size())
			return false;
		colHead.add(i, v);
		DynamicArray<CellT> newCol = new DynamicArray<>();
		for (int r = 0; r < rowHead.size(); r++)
			newCol.add(op.combine(rowHead.get(r), v));
		board.addCol(i, newCol);
		return true;
	}

	public RowT removeRow(int i) {
		if (i < 0 || i >= rowHead.size())
			throw new IndexOutOfBoundsException("row " + i);
		RowT old = rowHead.remove(i);
		board.removeRow(i);
		return old;
	}

	public ColT removeCol(int i) {
		if (i < 0 || i >= colHead.size())
			throw new IndexOutOfBoundsException("col " + i);
		ColT old = colHead.remove(i);
		board.removeCol(i);
		return old;
	}

	public RowT setRow(int i, RowT v) {
		if (i < 0 || i >= rowHead.size())
			throw new IndexOutOfBoundsException("row " + i);
		RowT old = rowHead.set(i, v);
		for (int c = 0; c < board.getNumCol(); c++)
			board.set(i, c, op.combine(v, colHead.get(c)));
		return old;
	}

	public ColT setCol(int i, ColT v) {
		if (i < 0 || i >= colHead.size())
			throw new IndexOutOfBoundsException("col " + i);
		ColT old = colHead.set(i, v);
		for (int r = 0; r < board.getNumRow(); r++)
			board.set(r, i, op.combine(rowHead.get(r), v));
		return old;
	}

	// --------------------------------------------------------
	// PROVIDED for you to help with testing
	// More testing code you can change further down...
	// --------------------------------------------------------

	/**
	 * Find the width we should use to print the specified column.
	 * 
	 * @param colIndex column index to specify which column of the grid to check
	 *                 width
	 * @return an integer to be used to for formatted printing of the column
	 */

	private int getColMaxWidth(int colIndex) {
		int ans = -1;
		for (int i = 0; i < this.getSizeRow(); i++) {
			int width = (this.getCell(i, colIndex)).toString().length();
			if (ans < width)
				ans = width;
		}
		return ans + 1;
	}

	/**
	 * Find the width we should use to print the rowHead.
	 * 
	 * @return an integer to be used to for formatted printing of the rowHead
	 */

	private int getRowHeadMaxWidth() {
		int ans = -1;
		for (int i = 0; i < this.getSizeRow(); i++) {
			int width = (rowHead.get(i)).toString().length();
			if (ans < width)
				ans = width;
		}
		return ans + 1;
	}

	/**
	 * Construct a string representation of the table.
	 * 
	 * @return a string representation of the table
	 */

	@Override
	public String toString() {

		if (getSizeRow() == 0 && getSizeCol() == 0) {
			return "Empty Table";
		}

		// basic info of op and size
		StringBuilder sb = new StringBuilder("============================\nTable\n");
		sb.append("Operation: " + op.getClass() + "\n");
		sb.append("Size: " + getSizeRow() + " rows, " + getSizeCol() + " cols\n");

		// decide how many chars to use for rowHead
		int rowHeadWidth = getRowHeadMaxWidth();
		int totalWidth = rowHeadWidth;
		DynamicArray<Integer> colWidths = new DynamicArray<>();
		sb.append(String.format(String.format("%%%ds", rowHeadWidth), " "));

		// colHead
		for (int i = 0; i < getSizeCol(); i++) {
			int colWidth = getColMaxWidth(i);
			colWidths.add(colWidth);
			totalWidth += colWidth + 1;
			sb.append(String.format(String.format("|%%%ds", colWidth), colHead.get(i)));
		}

		sb.append("\n" + String.format(String.format("%%%ds", totalWidth), " ").replace(" ", "-") + "\n");

		// row by row
		for (int i = 0; i < getSizeRow(); i++) {
			sb.append(String.format(String.format("%%%ds", rowHeadWidth), rowHead.get(i)));
			for (int j = 0; j < getSizeCol(); j++) {
				int colWidth = colWidths.get(j);
				sb.append(String.format(String.format("|%%%ds", colWidth), board.get(i, j)));
			}
			sb.append("\n");
		}
		sb.append("============================\n");
		return sb.toString();

	}

	// --------------------------------------------------------
	// example testing code... edit this as much as you want!
	// --------------------------------------------------------

	public static void main(String[] args) {
		StringAdder sa = new StringAdder();
		Table<String, String, String, StringAdder> stable = new Table<>(sa);
		stable.addRow(0, "red");
		stable.addRow(1, "yellow");
		stable.addCol(0, "apple");

		if (stable.getSizeRow() == 2 && stable.getSizeCol() == 1 &&
				stable.getCell(0, 0).equals("red apple") && stable.getCell(1, 0).equals("yellow apple")) {
			System.out.println("Yay 1");
		}
		// System.out.println(stable.toString());

		stable.addCol(1, "banana");
		stable.addCol(1, "kiwi");
		stable.addRow(2, "green");
		if (stable.getSizeRow() == 3 && stable.getSizeCol() == 3 && stable.getRowHead(2).equals("green")
				&& stable.getColHead(2).equals("banana") && stable.getCell(2, 1).equals("green kiwi")) {
			System.out.println("Yay 2");
		}
		// System.out.println(stable.toString());

		stable.removeRow(0);
		stable.setCol(2, "orange");
		if (stable.getSizeRow() == 2 && stable.getSizeCol() == 3 && stable.getRowHead(0).equals("yellow")
				&& stable.getColHead(2).equals("orange") && stable.getCell(0, 2).equals("yellow orange")) {
			System.out.println("Yay 3");
		}
		// System.out.println(stable.toString());

		Table<Integer, Integer, Integer, IntegerComb> itable = new Table<>(new IntegerAdder());
		for (int i = 0; i < 5; i++) {
			itable.addRow(itable.getSizeRow(), i + 1);
			itable.addCol(0, (i + 1) * 10);
		}
		if (itable.getSizeRow() == 5 && itable.getSizeCol() == 5 && itable.getCell(0, 0) == 51
				&& itable.getCell(4, 0) == 55 && itable.getCell(3, 4) == 14) {
			System.out.println("Yay 4");
		}
		// System.out.println(itable.toString());

		itable.setOp(new IntegerTimer());
		if (itable.getSizeRow() == 5 && itable.getSizeCol() == 5 && itable.getCell(0, 0) == 50
				&& itable.getCell(4, 0) == 250 && itable.getCell(3, 4) == 40) {
			System.out.println("Yay 5");
		}
		// System.out.println(itable.toString());

	}

}