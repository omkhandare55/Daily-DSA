class Solution {
    public int strStr(String haystack, String needle) {
        if(needle.length()>haystack.length()){
            return -1;
        }


        int end=needle.length();
        int ch=needle.charAt(0);
        for(int i=0;i<=haystack.length()-end;i++){
            if(haystack.charAt(i)==ch){
                String a=haystack.substring(i,i+end);
                if(a.equals(needle)){{
                    return i;
                }}
            }
        }

        return -1;
    }
}