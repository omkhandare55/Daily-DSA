class Solution {
    public String reverseWords(String s1) {
        StringBuilder sb=new StringBuilder();
        String []words=s1.split(" ");
        for(String s:words){
            StringBuilder temp=new StringBuilder();
            temp.append(s);
            temp.reverse();
            sb.append(temp);
            sb.append(" ");
        }
        return sb.toString().trim();
    }
}