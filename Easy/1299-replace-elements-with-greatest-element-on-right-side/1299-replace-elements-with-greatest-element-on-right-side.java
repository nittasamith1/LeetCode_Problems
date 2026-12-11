class Solution {
    public int[] replaceElements(int[] arr) {
        if(arr.length<2) return new int[]{-1};
        
        int[] res = new int[arr.length];

        int max = -1;
        for(int i=arr.length-1;i>=0;i--){
            res[i] = max;
            if(arr[i]> max ) max = arr[i];
        }
        return res;
    }
}