
public class HelloUC6 {
	    public static void main(String[] args) {

	        // No arguments case
	        if (args.length == 0) {
	            System.out.println("Hello, World!");
	        } else {
	            String names = "";

	            // Enhanced for loop
	            for (String name : args) {
	                names += name + ", ";
	            }

	            // Remove trailing ", "
	            if (names.length() > 0) {
	                names = names.substring(0, names.length() - 2);
	            }

	            // Print result
	            System.out.println("Hello, " + names + "!");
	        }
	    }
	

}
