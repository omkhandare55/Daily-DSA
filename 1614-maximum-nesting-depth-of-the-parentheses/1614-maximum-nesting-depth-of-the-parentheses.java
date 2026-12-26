class Solution {
    public int maxDepth(String s) {
        int max=0;
        int temp=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='('){
                temp++;
                max=Math.max(temp,max);
            }
            else if(s.charAt(i)==')')temp--;
        }
        return max;
    }
}