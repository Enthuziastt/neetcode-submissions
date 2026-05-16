class Solution {
    public boolean isPalindrome(String s) {

        int len = s.length();
        for (int i = 0, j = len - 1; i <= j; i++, j--) {
            char char_at_i = s.charAt(i);
            char char_at_j = s.charAt(j);

            if (!Character.isLetterOrDigit(char_at_i)) {
                while (!Character.isLetterOrDigit(char_at_i)) {
                    if (i < j) {
                        i++;
                        char_at_i = s.charAt(i);
                    } else {
                        break;
                    }
                }
            }
            if (!Character.isLetterOrDigit(char_at_j)) {
                while (!Character.isLetterOrDigit(char_at_j)) {
                    if (i < j) {
                        j--;
                        char_at_j = s.charAt(j);
                    } else {
                        break;
                    }
                }
            }
            char_at_i = Character.toLowerCase(s.charAt(i));
            char_at_j = Character.toLowerCase(s.charAt(j));

            if (char_at_i != char_at_j) {
                if (i < j) {
                    return false;
                }
            }
            // got my mistake, i think i was not changing the value of charat_i and j with loop.
            // i should avoid defining functions above, we ight need to change them going ahead
        }
        return true;
    }
}