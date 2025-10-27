import com.sun.source.tree.BreakTree;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static String clearSpase(String s) {
        return s.trim().replaceAll("\\s+", " ");
    }

    public static String normalStr(String s) {
        String[] str = s.split(" ");

        for (int w = 0; w < str.length; w++) {
            String word = str[w];
            word = word.toLowerCase();
            str[w] = Character.toUpperCase(word.charAt(0)) + word.substring(1);
        }
        return String.join(" ", str);
    }

    public static String clearStr(String s) {
        return s.replaceAll("[^\\p{L}\\p{N} _-]", "").replaceAll("\\s+", " ");
    }

    public static String ChekPrefAndSuff(String s) {
        if (s.startsWith(" ") || s.startsWith("-") || s.startsWith("_")) {
            s = s.replaceAll("^[- _]+", "");
        }
        if (s.endsWith(" ") || s.endsWith("-") || s.endsWith("_")) {
            s = s.replaceAll("[- _]+$", "");
        }

        return s;
    }

    public static boolean isPrice(String s) {
        if (!s.contains("Цена:") && !s.contains("Price:")) {
            throw new IllegalArgumentException("Укажите цену в формате 'Цена: ' или 'Price' ");
        } else return true;
    }

    public static String clearPrice(String s) {
        String price = s.substring(s.indexOf(':') + 1);
        price = price.trim().replaceAll("[^\\p{N},.]", "");
        if (price.contains(",") && price.contains(".")) {
            price = price.replaceAll(",", "");
        } else if (price.contains(",")) {
            price = price.replace(',', '.');
        }

        return price;
    }

    public static double parseDouble(String prise) {
        return Double.parseDouble(prise);
    }

    public static String normallStr(String s) {
        s = s.trim().replaceAll("\\s+", "");

        return s;
    }

//    public static String repeatCompression(String s) {
//
//        StringBuilder sb = new StringBuilder(s);
//
//        for (int w = 1; w < sb.length() - 1; w++) {
//            int counter = 2;
//            int endChar = 0;
//            if (sb.charAt(w) == sb.charAt(w - 1)) {
//                while (w + 1 < sb.length() && sb.charAt(w) == sb.charAt(w + 1)) {
//                   counter ++;
//                }
//
//                String strCounter = Integer.toString(counter);
//                sb.replace(w, endChar, strCounter);
//            }
//
//        }
//
//        return sb.toString();
//
//    }

    public static int sumDigits(int n) {
        if (n < 10) return n;

        return sumDigits(n / 10) + sumDigits(n % 10);
    }

    public static String reverse(String s) {
        if (s == null) return null;
        if (s.length() <= 1) return s;

        return reverse(s.substring(1)) + s.charAt(0);
    }

    public static String ectsGrade(int score) {

        int bucket = score / 10;
        String grade = switch (bucket) {
            case 1, 2, 3, 4 -> "F";
            case 5 -> "E";
            case 6 -> "D";
            case 7 -> "C";
            case 8 -> "B";
            case 9, 10 -> "A";
            default -> "Invalid"; };

        return grade;
    }

    public static int daysInMonth (int month, boolean leap){
        int numberDays = switch (month){
            case 1, 3, 5, 7, 8, 10, 12 -> 31;
            case 4, 6, 9, 11 -> 30;
            case 2 -> (leap ? 29 : 28);
            default -> -1; };

        return numberDays;
    }


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();
//        System.out.println(repeatCompression(s));
//        boolean isPrice = isPrice(s);
//        if (isPrice) System.out.printf("%.2f", parseDouble(clearPrice(s)));

        int n = sc.nextInt();
        System.out.println("Leap year? 'true' or 'false'");
        boolean leap = sc.hasNext();

        System.out.println(daysInMonth(n, leap));


    }
}