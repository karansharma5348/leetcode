class Solution {
    public int peakIndexInMountainArray(int[] arr) {
        int low = 0;
        int high = arr.length-1;
        int ans = 0;
        while(low <= high){
            int mid = (low+high)/2;
            if(arr[mid] > arr[mid-1]){
                low = low + 1;
            }else{
                ans = mid-1;
                high = high-1;
            }
        }
        return ans;
    }
}