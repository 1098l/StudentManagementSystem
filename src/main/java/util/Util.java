package util;

import java.util.Locale;

public class Util {

    public static String toTitleCase(String str){

        if (str == null || str.isEmpty()){
            return str;
        }

        String[] words = str.trim().split("\\s+");
        String result = "";

        for (String word : words){

            String formattedWord = word.substring(0, 1).toUpperCase()
            + word.substring(1).toLowerCase();

            if (!result.isEmpty()){
                result += " ";
            }
            result += formattedWord;
        }
        return result;
    }
}
