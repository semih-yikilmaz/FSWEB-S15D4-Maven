package org.example;


import java.sql.SQLOutput;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
    }
    public static boolean checkForPalindrome(String text){
        char[] textChars = text.toLowerCase(Locale.ENGLISH).replaceAll("[\\p{P}\\s]", "").toCharArray();
        LinkedList<Character> chars = new LinkedList<>();
        for (char c : textChars) {
            chars.add(c);
        }
        while(chars.size()>1){
            if(chars.getFirst().equals(chars.getLast())){
                chars.removeFirst();
                chars.removeLast();
            } else {
                return false;
            }
        }
        return true;
    }

    public static String convertDecimalToBinary (int sayi){
        if (sayi == 0) {
            return "0";
        }
        LinkedList<Integer> result = new LinkedList<>();
        while(sayi>0){
            int artan = sayi%2;
            result.push(artan);
            sayi = sayi/2;
        }

        String stringSayi = "";
        while(!result.isEmpty()){
            stringSayi += result.pop();
        }

        return stringSayi;
    }
}