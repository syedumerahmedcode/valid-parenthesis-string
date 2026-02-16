public class Solution {

    public boolean checkValidString(String s) {
        /**
         * Solved using greedy approach
         */
        // minimum possoble open parenthesis
        int minOpen = 0;
        // maximum possoble open parenthesis
        int maxOpen = 0;

        for (char c : s.toCharArray()) {
            if (c == '(') {
                // Treat this as an open parenthesis
                minOpen++;
                maxOpen++;
            } else if (c == ')') {
                minOpen--;
                maxOpen--;
            } else {
                // '*' can be treated as '(', ')' or ""
                //Treat '*' as ')'
                minOpen--;
                //Treat '*' as '('
                maxOpen++;
            }

            // If at any point maxOpen becomes -ve, it means that there are too many ')'
            if (maxOpen < 0) {
                return false;
            }

            // minOpen should never be negative, as we cannot have unmatched ')' without '('
            // so we reset it back to 0
            minOpen = Math.max(minOpen, 0);
        }
        // If minOpen is zero, it means that all '(' will be matched by ')'
        return minOpen == 0;        
    }

}
