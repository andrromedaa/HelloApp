
public class HelloUC4 {
	    public static void main(String[] args) {

	        String names = "";

	        // No arguments case
	        if (args.length == 0) {
	            names = "World";
	        } else {
	            // Using enhanced for loop
	            boolean first = true;

	            for (String name : args) {
	                if (!first) {
	                    names += ", ";
	                }
	                names += name;
	                first = false;
	            }
	        }

	        // Print greeting
	        System.out.println("Hello, " + names + "!");
	    }
	}



