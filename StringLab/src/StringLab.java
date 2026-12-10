import java.util.Locale;
import java.util.Scanner;
public class StringLab {
    public static void main() {
        Scanner s = new Scanner(System.in);
        IO.println("Please enter your name");
        String name = s.nextLine();
        IO.println(greet(name));
        IO.println("your name reversed is " + reverse(name));
        IO.println("your name in (last, first) is " + lastFirst(name));
        IO.println("your name has " + countVowels(name) + " vowels");
        IO.println("TH occurs " + countTh(name) + " times in your name");
    }
    public static String greet(String name) {
        return "Hello " + name + "! Have a nice day 😊";
    }
    public static String reverse(String str) {
        String newStr = "";
        for (int i = 0; i < str.length(); i++) {
            newStr += str.substring(str.length() + (-1 -i), str.length()-i);
        }
        return newStr;
    }
    public static String lastFirst(String name) {
        try {
            int endIndexOfLast = 0;
            char currentChar = name.charAt(0);
            while (currentChar != ' ') {
                currentChar = name.charAt(endIndexOfLast);
                endIndexOfLast++;
            }
            return name.substring(endIndexOfLast) + ", " + name.substring(0, endIndexOfLast - 1);
        } catch (RuntimeException e) {
            return "Boyd, Blake (cuz you didn't enter your name right)";
        }
    }
    public static int countVowels(String str){
        int numVowels = 0;
        for (int i = 0; i < str.length(); i ++) {
            if (str.substring(i, i + 1).equals("a") || str.substring(i, i + 1).equals("e") || str.substring(i, i + 1).equals("i") || str.substring(i, i + 1).equals("o") || str.substring(i, i + 1).equals("u")) {
                numVowels++;
            }
        }
        return numVowels;
    }
    public static int countTh(String str) {
        int numTh = 0;
        str = str.toLowerCase();
        for (int i = 0; i < str.length(); i++){
            if (str.substring(i, i + 1).equals("t") && str.substring(i + 1, i + 2).equals("h")) {
                numTh ++;
            }
        }
        return numTh;
    }
}
