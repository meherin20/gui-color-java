// TO DO: add your implementation and JavaDoc

/**
 * Combiner that repeats a string a given number of times.
 * combine(s, n) returns s concatenated with itself n times.
 */
public class StringTimer implements Combiner<String, Integer, String> {

	/**
	 * Returns the first operand repeated the number of times given by the second.
	 * @param operand1 the string to repeat
	 * @param operand2 the number of repetitions (0 or negative yields empty string)
	 * @return repeated string, or empty string if operand2 is 0 or negative
	 */
	public String combine(String operand1, Integer operand2){
		if (operand2 == null || operand2 <= 0)
			return "";
		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < operand2; i++)
			sb.append(operand1);
		return sb.toString();
	}
	
	// --------------------------------------------------------
	// example testing code... edit this as much as you want!
	// --------------------------------------------------------

	public static void main(String[] args){
		StringTimer st = new StringTimer();
		if (st.combine("a",1).equals("a") && st.combine("ab",3).equals("ababab")
			&& st.combine("abc",-1).equals("")) {
			System.out.println("Yay 1");
		}

	}
}