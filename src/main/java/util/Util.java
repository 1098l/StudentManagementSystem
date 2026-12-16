package util;

public class Util {

    /**
     * Converts a string into title case by capitalizing the first letter
     * of each word and converting the remaining letters to lowercase.
     * Multiple spaces between words are reduced to a single space
     *
     * @param str the string to convert
     * @return the converted title case string, or the original value if the input is null or empty
     */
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
