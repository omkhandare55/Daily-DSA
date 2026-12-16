class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        char[] chars = magazine.toCharArray();
        for (char ch : ransomNote.toCharArray()) {
            boolean found = false;
            for (int i = 0; i < chars.length; i++) {
                if (chars[i] == ch) {
                    chars[i] = '#';
                    found = true;
                    break;
                }
            }
            if (!found) {
                return false;
            }
        }
        return true;
    }
}