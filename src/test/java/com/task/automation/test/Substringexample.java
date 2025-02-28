package com.task.automation.test;

public class Substringexample {
    public static int countOccurrences(String str, String sub) {
        int count = 0;
        int index = 0;

        while ((index = str.indexOf(sub, index)) != -1) {
            count++;
            index += sub.length();
        }
        return count;
    }

    public static void main(String[] args) {
        String str = "Hello, Word! Word!";
        String sub = "Word";
        System.out.println(countOccurrences(str, sub)); // Output: 2
    }

}
