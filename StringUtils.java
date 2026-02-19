package week05;

import java.util.Arrays;

public class StringUtils {

    public static String reverse(String s) {
        StringBuilder sb = new StringBuilder();
        for (int i = s.length() - 1; i >= 0; i--) {
            sb.append(s.charAt(i));
        }
        return sb.toString();
    }

    public static boolean areAnagrams(String s1, String s2) {
        if (s1.length() != s2.length()) {
            return false;
        }

        char[] arr1 = s1.toCharArray();
        char[] arr2 = s2.toCharArray();

        Arrays.sort(arr1);
        Arrays.sort(arr2);

        return Arrays.equals(arr1, arr2);
    }

    public static String explodeString(String s) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            result.append(s.substring(0, i + 1));
        }
        return result.toString();
    }

    public static String sortString(String s) {
        char[] c = s.toCharArray();
        Arrays.sort(c);
        return new String(c);
    }
     public static String swapFirstLast(String s) {
    StringBuilder sb = new StringBuilder();
    String[] s_array = s.split(" ");

    for (int i = 0; i < s_array.length; i++) {

        char[] c = s_array[i].toCharArray();

        if (c.length > 1) {
            char temp = c[0];
            c[0] = c[c.length - 1];
            c[c.length - 1] = temp;
        }

        sb.append(new String(c));
        sb.append(" ");
    }

    return sb.toString().trim();
}

    public static void main(String[] args) {

        System.out.println(reverse("Hello"));         
        System.out.println(areAnagrams("Baku", "aBku")); 
        System.out.println(explodeString("Baku"));    
        System.out.println(sortString("dcba"));  
        System.out.println(swapFirstLast("This is PP2 Spring 2026")) ;     
    }
}

