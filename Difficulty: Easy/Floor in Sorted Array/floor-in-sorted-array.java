class Solution {
    public int findFloor(int[] arr, int x) {
        // code here
        int index=-1;
        for(int i=arr.length-1;i>=0;i--){
            if(arr[i]<=x){
                index=i;break;
            }
        }
        return index;
    }
}
