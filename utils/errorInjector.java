package utils;

import java.util.Random;

public class errorInjector {

    private static Random rand = new Random();

    // Flip one random bit
    public static String injectError(String data) {

        int pos = rand.nextInt(data.length());

        char[] arr = data.toCharArray();

        arr[pos] = (arr[pos] == '0') ? '1' : '0';

        System.out.println("Error injected at position: " + (pos + 1));

        return new String(arr);
    }
}