//
// Name: Ang, Kenneth
// Project: #1
// Due: 2-18-2025
// Course: cs-2400-03-sp25
//
// Description:
// Client page that accepts arguments that willl indicate whether or not they are JavaKeywords or not.
// Will print out all JavaKeyowrds along wiht the amount. Provides test for unimplemented methods.


import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class JavaKeywords {
    public static void main(String[] args) {

        BagInterface<String> link = new LinkedBag<>();

        int argCount = args.length;

        String fileName = "javakeywords.txt";

        try {
            File file = new File(fileName);
            Scanner scnr = new Scanner(file);

            while (scnr.hasNext()) {
               link.add(scnr.next());
            }

            scnr.close();
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + fileName);
        }

       System.out.println("Java Keywords by Kenneth Ang\n");
       System.out.println(link.getCurrentSize() + " Java keywords loaded\n");

       for(int i = 0; i < argCount; i++ ) {
            if (link.contains(args[i])){
                System.out.println(args[i] + " is a keyword");
            }
            else {
                System.out.println(args[i] + " is not a keyword ");
            }
       }
	   System.out.println();

       Object[] keywords = link.toArray(); // toArray() returns Object[]
        for (int i = 0; i < keywords.length; i++) {
            String keyword = (String) keywords[i]; // Cast each element to String
            System.out.printf("%-12s ", keyword); // Use %-12s for left-aligned formatting.
            if ((i + 1) % 6 == 0) {
                System.out.println(); // Move to the next line after every 6 keywords.
            }
        }

		System.out.println("\n");
        System.out.println("Testing outputs for methods isEmpty(), remove(), remove(T anEntry), clear(), and getFrequencyOf()\n");
        System.out.println("Testing isEmpty() with a full bag.\nReturn: " + link.isEmpty());
		System.out.println("Testing remove().\nReturn: " + link.remove());//should remove while because that was the last node added
		link.add("super");
		System.out.println("Testing getFrequecyOf(), after adding an additonal object of super.\nReturn: " + link.getFrequencyOf("super"));
		System.out.println("Testing remove(T anEntry) with the word super.\nReturn: " + link.remove("super"));
		link.clear();
		System.out.println("Testing clear() by checking if isEmpty is true. \nReturn: " + link.isEmpty()); 


}
    
}
