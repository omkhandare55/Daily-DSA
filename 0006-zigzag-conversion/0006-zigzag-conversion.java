class Solution {
    public String convert(String s, int numRows) {
        if (numRows == 1) {
            return s;
        }

        StringBuilder result = new StringBuilder();
        int n = s.length();
        int cycleLen = 2 * numRows - 2;

        for (int row = 0; row < numRows; row++) {
            for (int j = row; j < n; j += cycleLen) {
                // Character on the downward leg
                result.append(s.charAt(j));
                // Character on the upward leg (middle rows only)
                if (row > 0 && row < numRows - 1) {
                    int second = j + cycleLen - 2 * row;
                    if (second < n) {
                        result.append(s.charAt(second));
                    }
                }
            }
        }

        return result.toString();
    }
}