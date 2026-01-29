// TO DO: add your implementation and JavaDoc

/**
 * Combiner that counts how many times the second string appears as a substring of the first.
 */
public class SubstringCounter implements Combiner<String, String, Integer> {

	/**
	 * Counts occurrences of operand2 as a contiguous substring in operand1.
	 * @param operand1 the string to search in
	 * @param operand2 the substring to count
	 * @return the number of times operand2 appears in operand1
	 */
	public Integer combine(String operand1, String operand2){
		if (operand1 == null || operand2 == null || operand2.length() == 0)
			return 0;
		int count = 0;
		int start = 0;
		int idx;
		while ((idx = operand1.indexOf(operand2, start)) != -1) {
			count++;
			start = idx + 1;
		}
		return count;
	}
	
	// --------------------------------------------------------
	// example testing code... edit this as much as you want!
	// --------------------------------------------------------

	public static void main(String[] args){
		SubstringCounter sc = new SubstringCounter();
		if (sc.combine("abab","ab") == 2 && sc.combine("aa","aab") == 0
			&& sc.combine("23232","232") == 2 
			&& sc.combine("helloabchelloddefzdfjhello","hello")==3) {
			System.out.println("Yay 1");
		}

	}
}