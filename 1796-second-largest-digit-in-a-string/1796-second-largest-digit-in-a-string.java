class Solution {
    public int secondHighest(String s) {
        int max_first = -1;
        int max_second = -1;

        for (char ch : s.toCharArray()) {

            if (Character.isDigit(ch)) // to check if the char is digit or not 
            {
                int num = ch - '0';
                if (num > max_first) {
                    max_second = max_first;
                    max_first = num;
                }
                else if (num < max_first && num > max_second) {
                    max_second = num;
                }
            }
        }

        return max_second;
    }
}