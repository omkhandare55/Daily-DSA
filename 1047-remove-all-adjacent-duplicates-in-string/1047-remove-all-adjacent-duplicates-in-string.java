class Solution {
    public String removeDuplicates(String s) {
        if (s.length() == 1)
            return s;
        StringBuilder sb = new StringBuilder();
        int j = 0;
        sb.append(s.charAt(j));
        for (int i = 1; i < s.length(); i++) {
            if (sb.length() > 0 && sb.charAt(sb.length() - 1) == s.charAt(i)) {
                sb.deleteCharAt(sb.length() - 1);
            } else {
                sb.append(s.charAt(i));
            }
        }
        return sb.toString();
    }
}