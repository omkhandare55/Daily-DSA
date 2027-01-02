class Solution {
    public int secondHighest(String s) {
        int max = -1;
        int max2 = -1;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) <= '9' && s.charAt(i) >= '0') {
                int temp = s.charAt(i) - '0';
                if (temp > max) {
                    max2 = max;
                    max = temp;
                } else if (temp > max2 && temp < max) {
                    max2 = temp;
                }
            }
        }
        return max2;
    }
}