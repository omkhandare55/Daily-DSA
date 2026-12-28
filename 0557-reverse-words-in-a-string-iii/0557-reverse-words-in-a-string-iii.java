class Solution {
    public String reverseWords(String s1) {
        StringBuilder sb = new StringBuilder();
		String[] words = s1.split(" ");
		for (String i : words) {
			StringBuilder temp = new StringBuilder();
			temp.append(i);
			sb.append(temp.reverse());
			sb.append(" ");
		}
		System.out.println(sb.toString().trim());
		return sb.toString().trim();
    }
}