/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package viva2;

/**
 *
 * @author Nur Hasna Nadirah
 */
import java.util.Scanner;
public class Viva2 {

    /**
     * @param args the command line arguments
     */
    public static String getLargestNum(String num) {
        String digits = extractDigits(num);
        char[] arr = digits.toCharArray();
        
        bubbleSort(arr, false);
        
        return new String(arr);
    }
    public static String getSmallestNum(String num) {
        String digits = extractDigits(num);
        char[] arr = digits.toCharArray();
        
        bubbleSort(arr, true);
        
        String result = "";
        for(int i = 0; i < arr.length; i++) {
            if(arr[i] != '0') {
                result += arr[i];
            }
        }
        return result;
    }
    public static String extractDigits(String s) {
        String result = "";
        for(int i = 0; i < s.length(); i++) {
            if(Character.isDigit(s.charAt(i))) {
                result += s.charAt(i);
            }
        }
        return result;
    }
    public static void bubbleSort(char[] arr, boolean ascending) {
        for(int i = 0; i < arr.length - 1; i++) {
            for(int j = 0; j < arr.length - 1 - i; j++) {
                if(ascending && arr[j] > arr[j + 1]) {
                    char temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                } else if(!ascending && arr[j] < arr[j + 1]) {
                    char temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter order code: ");
        String input = scanner.nextLine();
        
        System.out.println("Largest possible number: " + getLargestNum(input));
        System.out.println("Smallest possible number: " + getSmallestNum(input));
    }
}
