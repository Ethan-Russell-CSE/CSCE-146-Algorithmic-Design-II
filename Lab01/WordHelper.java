/*
 * Written by Ethan Russell
 */

public class WordHelper {
  public static String[] sortByVowels(String[] strings) {
    String[] output = new String[strings.length];
    int sorted = 0;
    int least_vowels = 0;
    int second_least_vowels = -1;
    // continue until the number of sorted words is equal to the total number of
    // words
    while (sorted < strings.length) {
      for (int i = 0; i < strings.length; i++) {
        String string = strings[i].toLowerCase();
        int vowels = 0;
        // count vowels in string
        for (int j = 0; j < strings[i].length(); j++) {
          char c = string.charAt(j);
          if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u' || c == 'y') {
            vowels++;
          }
        }

        // add current word to output if current word has the least number of vowels in
        // the array
        if (vowels == least_vowels) {
          output[sorted] = strings[i];
          sorted++;
        } else if (vowels > least_vowels && (vowels < second_least_vowels || second_least_vowels == -1)) {
          second_least_vowels = vowels;
        }
      }
      least_vowels = second_least_vowels;
      second_least_vowels = -1;
    }
    return output;
  }

  public static String[] sortByConsonants(String[] strings) {
    String[] output = new String[strings.length];
    int sorted = 0;
    int least_consonants = 0;
    int second_least_consonants = -1;
    while (sorted < strings.length) {
      for (int i = 0; i < strings.length; i++) {
        String string = strings[i].toLowerCase();
        int consonants = 0;
        // count consonants in the string
        for (int j = 0; j < strings[i].length(); j++) {
          char c = string.charAt(j);
          // what ist not a consonant must be a vowel
          if (c != 'a' && c != 'e' && c != 'i' && c != 'o' && c != 'u' && c != 'y') {
            consonants++;
          }
        }

        if (consonants == least_consonants) {
          output[sorted] = strings[i];
          sorted++;
        } else if (consonants > least_consonants
            && (consonants < second_least_consonants || second_least_consonants == -1)) {
          second_least_consonants = consonants;
        }
      }
      least_consonants = second_least_consonants;
      second_least_consonants = -1;
    }
    return output;
  }

  // public static String[] sortByConsonants(String[] strings) {
  // String[] output = strings.clone();
  // for (int i = 0; i < output.length; i++) {
  // for (int j = 0; j < output.length - i - 1; j++) {
  // int first_consonants = 0;
  // int second_consonants = 0;
  // for (int c = 0; c < output[j].length(); c++) {
  // char ch = output[j].charAt(c);
  // if (ch != 'a' && ch != 'e' && ch != 'i' && ch != 'o' && ch != 'u' && ch !=
  // 'y') {
  // first_consonants++;
  // }
  // }
  //
  // for (int c = 0; c < output[j + 1].length(); c++) {
  // char ch = output[j + 1].charAt(c);
  // if (ch != 'a' && ch != 'e' && ch != 'i' && ch != 'o' && ch != 'u' && ch !=
  // 'y') {
  // second_consonants++;
  // }
  // }
  //
  // if (first_consonants > second_consonants) {
  // String temp = output[j];
  // output[j] = output[j + 1];
  // output[j + 1] = temp;
  // }
  //
  // }
  // }
  // return output;
  // }
  //
  public static String[] sortByLength(String[] strings) {
    String[] output = new String[strings.length];
    int sorted = 0;
    int least_chars = 0;
    int second_least_chars = -1;
    while (sorted < strings.length) {
      for (int i = 0; i < strings.length; i++) {
        int chars = strings[i].length();

        if (chars == least_chars) {
          output[sorted] = strings[i];
          sorted++;
        } else if (chars > least_chars && (chars < second_least_chars || second_least_chars == -1)) {
          second_least_chars = chars;
        }
      }
      least_chars = second_least_chars;
      second_least_chars = -1;
    }
    return output;
  }
}
