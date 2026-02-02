/**
 *  Java program to find how many times is met element in ArrayList.
 */

package com.mycollections;

import java.util.*;

/**
 *  Main class.
 */
public class Main {

    // Main method to run java program.
    public static void main(String[] args) {

        // Creating an empty ArrayList.
        ArrayList<Boolean> myList = new ArrayList<Boolean>();

        // Adding elements to myList.
        myList.add(true);
        myList.add(false);
        myList.add(false);
        myList.add(true);
        myList.add(true);

        // Printing myList to console.
        System.out.println(myList);

        // Find frequency of true elements.
        int num = Collections.frequency(myList, true);

        // Printing the result to console.
        System.out.print(" Frequency of true is " + num);

    }
}