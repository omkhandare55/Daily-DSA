class Solution {
    public int findPeakElement(int[] arr) {
        int pre=0;
        for(int i=1;i<arr.length;i++) {
            if(i==arr.length-1){
                if(arr[i]>arr[pre])return i;
            }
			else if(arr[i]>arr[pre] && arr[i]>arr[i+1])return i;
            pre++;
		}
        return 0;
    }
}