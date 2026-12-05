class Solution {
    public String resultingString(String s) {
         StringBuilder stack = new StringBuilder();

    for (char ch : s.toCharArray()) {

        if (stack.length() > 0) {

            char top = stack.charAt(stack.length() - 1);

            // Check if characters are consecutive
            if (Math.abs(top - ch) == 1 ||
                Math.abs(top - ch) == 25) {

                // Remove the previous character
                stack.deleteCharAt(stack.length() - 1);

                continue;
            }
        }

        // Add current character
        stack.append(ch);
    }

    return stack.toString();
    }
}