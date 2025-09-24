import java.util.Scanner;
import java.util.Stack;

public class ReverseStringUsingStack {
    public static void main(String[] args) {
        String input = "Xin chào các bạn";
        System.out.println("Chuỗi ban đầu:" + input);
        String reversed = reverseString(input);
        System.out.println("Chuỗi sau khi đảo là: " + reversed);
    }
    public static String reverseString(String str) {
        Stack<String> stack = new Stack<>();
        String[] words = str.split(" ");

        // Push từng từ vào stack
        for (String word : words) {
            stack.push(word);
        }

        // Pop ra ghép thành chuỗi mới
        StringBuilder reversed = new StringBuilder();
        while (!stack.isEmpty()) {
            reversed.append(stack.pop()).append(" ");
        }

        return reversed.toString().trim();
    }
}
