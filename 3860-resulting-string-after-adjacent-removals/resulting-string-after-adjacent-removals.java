
class Solution {
    public String resultingString(String s) {

        StringBuilder stack = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {

            char curr = s.charAt(i);

            if (stack.length() > 0) {

                char top = stack.charAt(stack.length() - 1);

                if (Math.abs(top - curr) == 1 ||
                    (top == 'a' && curr == 'z') ||
                    (top == 'z' && curr == 'a')) {

                    stack.deleteCharAt(stack.length() - 1);
                    continue;
                }
            }

            stack.append(curr);
        }

        return stack.toString();
    }
}
