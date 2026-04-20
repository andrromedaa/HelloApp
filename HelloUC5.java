
public class HelloUC5 {
	    public static void main(String[] args) {

	        String names = "";

	        // Check for no arguments
	        if (args.length == 0) {
	            names = "World";
	        } else {
	            boolean first = true;

	            // Enhanced for loop
	            for (String name : args) {
	                if (!first) {
	                    names += ", ";
	                }
	                names += name;
	                first = false;
	            }
	        }

	        // Final output
	        System.out.println("Hello, " + names + "!");
	    }
	}
