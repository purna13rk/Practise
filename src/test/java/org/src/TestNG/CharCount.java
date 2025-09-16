package org.src.TestNG;

import java.util.HashMap;
import java.util.HashSet;

public class CharCount {
    public static void main(String[] args) {
        String s="Hello";
        String S=s.toLowerCase();
        String S1= S.replaceAll("\\s","");
        System.out.println(S1);
       // HashMap<Character, Integer> charCount = new HashMap<>();
        HashMap<Character, Integer> charCount = new HashMap<>();

        for (char ch : S1.toCharArray()) {
            charCount.put(ch, charCount.getOrDefault(ch, 0) + 1);
           

            }
        System.out.println(charCount);
        }


    }


