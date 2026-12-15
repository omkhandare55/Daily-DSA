class Solution {
    public int strStr(String haystack, String needle) {
        for(int i=0;i <= haystack.length() - needle.length();i++){
            if(haystack.charAt(i)==needle.charAt(0)){
                int temp=i;
                int j=0;
                while(haystack.charAt(temp)==needle.charAt(j)){
                    if(j==needle.length()-1){
                        return i;
                    }
                    temp++;
                    j++;
                }
            }
        }
        return -1;
    }
}