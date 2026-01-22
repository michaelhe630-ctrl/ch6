import java.util.Scanner;
public class Ch6 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("PPAP (include period at the end)");
        String p = in.nextLine();
        System.out.println(ppap(p));
        System.out.print("Enter a string");
        String word = in.nextLine();
        System.out.println(isPalindrome(word));
        System.out.println("Enter a positive integer");
        int number = in.nextInt();
        System.out.println("Binary of " + number + " is " + convertToBinary(number));
        in.nextLine();
        System.out.print("Enter a sentence or word and I will generate pigLatin");
        String r = in.nextLine();
        System.out.print(translateSentence(r));
    }

    public static String ppap (String str) {
        String back = str.substring(9, str.indexOf(","));
        String front = str.substring(str.indexOf(",")+10, str.length()-1);
        return "UH! " + front + " " + back;

    }

    public static boolean isPalindrome(String str) {
        str = str.toLowerCase();
        String newStr = "";
        String nonLetters = ",.:;()[]{}!@#$%^&*? ";
        for (int i =0; i<str.length(); i++) {
            String letter = str.substring(i, i+1);
            if (!nonLetters.contains(letter)) {
                newStr += letter;
            }
        }
        System.out.println(newStr);
        for(int i = 0; i<newStr.length(); i++) {
            String front = newStr.substring(i, i+1);
            String back = newStr.substring(newStr.length()-1-i, newStr.length()-i);
            if (!front.equals(back)) return false;
        }
        return true;
    }

    public static String convertToBinary (int num) {
        String binary = "";
        while (num >0) {
            int remainder = num % 2;
            binary = remainder + binary;
            num = num/2;
        }
        return binary;
    }

    public static String pigLatin (String word) {
        if (word.length() <=2) {
            return word;
        }
        else return word.substring(1) + word.charAt(0) + "ay";
    }

    public static String translateSentence(String sentence) {
        sentence = sentence + " ";
        while (sentence.contains(" ")) {
            pigLatin(sentence.substring(0, sentence.indexOf(" ")) + " ");
            sentence = sentence.substring(sentence.indexOf(" ")+1);
        }
        return sentence;
    }
}


