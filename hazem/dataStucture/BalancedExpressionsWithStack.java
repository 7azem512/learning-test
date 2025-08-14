package hazem.dataStucture;

import java.util.Stack;

public class BalancedExpressionsWithStack {

    public static Boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();

        for (char c : s.toCharArray()) {
            // إذا كان الحرف هو قوس فتح، نضيفه إلى الكَتلة
            if (c == '(' || c == '{' || c == '[') {
                stack.push(c);
            }
            // إذا كان الحرف هو قوس إغلاق
            else if (c == ')' || c == '}' || c == ']') {
                // إذا كانت الكَتلة فارغة، فإن التعبير غير صحيح
                if (stack.isEmpty()) {
                    return false;
                }

                // نقوم بإزالة القوس العلوي من الكَتلة
                char top = stack.pop();

                // نتحقق من التطابق بين القوس العلوي والقوس الحالي
                if ((c == ')' && top != '(') ||
                        (c == '}' && top != '{') ||
                        (c == ']' && top != '[')) {
                    return false;
                }
            }
        }

        // إذا كانت الكَتلة لا تزال تحتوي على عناصر، فإن التعبير غير صحيح
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        String test1 = "({[]})"; // صحيح
        String test2 = "({[)]}"; // غير صحيح
        String test3 = "((()))"; // صحيح
        String test4 = "([)]";   // غير صحيح

        System.out.println("Test 1: " + isValid(test1)); // true
        System.out.println("Test 2: " + isValid(test2)); // false
        System.out.println("Test 3: " + isValid(test3)); // true
        System.out.println("Test 4: " + isValid(test4)); // false
    }
}