//string methods

public class tutorial14 {
    public static void main(String[] args) {
        // String name="Junaid";
        // System.out.println(name);
        // int value=name.length();
        // System.out.println(value);

        // String lString=name.toLowerCase();
        // System.out.println(lString);

        
        // String uString=name.toUpperCase();
        // System.out.println(uString);

        //trim method is used to delete all spaces from the letter
        // String nonTrimmedString="   Junaid Zafar   ";
        // System.out.println(nonTrimmedString);

        //After trim method....
        // String trimmedString=nonTrimmedString.trim();
        // System.out.println(trimmedString);

        //substring method
        // System.out.println(name.substring(2));
        // System.out.println(name.substring(3,6));

        //Replace a charector to charector or string to stringin a string.
        // System.out.println(name.replace('J','h'));
        // System.out.println(name.replace("naid", "xyz"));
        // System.out.println(name.replace("a", "xyz"));

        //String start with...
        // System.out.println(name.startsWith("Jun"));
        // System.out.println(name.endsWith("id"));

        //we find the charector using index  in string...
        // System.out.println(name.charAt(1));

        // String modifiedName="junaidaid";
        //if string or char is not match than it returns -1
        // System.out.println(modifiedName.indexOf("aid"));
        // System.out.println(modifiedName.indexOf("aid",4));
        // System.out.println(modifiedName.lastIndexOf("aid"));
        // System.out.println(modifiedName.lastIndexOf("i",7));

        //if we wanted to compare the string then we use this function not the compare operator
        // System.out.println(name.equals("Junaid"));

        //this function only compare the string not check the uppercase or lowercase latters
        // System.out.println(name.equalsIgnoreCase("junaid"));

        //*******************Escape Sequence********************* 
        System.out.println("I am escape sequence \n \" double qoute \" ");

    }
}
