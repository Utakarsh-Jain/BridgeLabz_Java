/*
Extra Problems - Problem 2
Reverse a String
Problem:
Write a Java program to reverse a given string without using any built-in reverse
functions.
Name: Utakarsh Jain
Date: 28/09/2026
Approach: Traverse the string from the last index to the first and append each character to a new string.
*/
import java.util.*;
public class ReverseString {
    // Reads a string and delegates reversal to the method.
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine();
        ReverseString obj = new ReverseString();
        obj.reverseString(str);
        sc.close();
    }
    // Builds the reversed string and prints it.
    public void reverseString(String str) {
        String reversedStr = "";
        for (int i = str.length() - 1; i >= 0; i--) { //looping through the string from backwards
            reversedStr += str.charAt(i); //adding all the elements to the new string
        }
        System.out.println("Reversed string: " + reversedStr);
    }
}
