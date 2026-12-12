class Solution {
    public long weightedSum(int[] parent, int[] nums) {
        
        int n = parent.length;
        
        int[] depth = new int[n];
        
        depth[0]=1;
        int height =1;
        
        for(int i=1;i<n;i++){
            
            if(depth[i]!=0){
                continue;}

            int node = i;

            while(depth[node]==0){
                node = parent[node];
            }
            int d = depth[node];
            
            node = i;
            
            while(depth[node]==0){
                depth[node]=++d;
                height = Math.max(height,depth[node]);
                node = parent[node];
            }
        }

        long weigth_sum =0;

        for(int i=0;i<n;i++){
            weigth_sum +=(long) nums[i]*(height - depth[i]+1);
        }
        
        return weigth_sum;
    }
}