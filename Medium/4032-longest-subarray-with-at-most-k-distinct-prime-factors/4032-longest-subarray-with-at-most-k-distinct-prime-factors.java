class Solution {
    public List PrimeFactors(int numb){
        List<Integer> Factors = new ArrayList<>();

        for(int i=2;i*i<=numb;i++){
            
            if(numb%i==0) Factors.add(i);
            
            while(numb%i==0){
                numb /= i;
            }
        }
        if(numb>1) Factors.add(numb);
        
        return Factors;
    }
    public int longestSubarray(int[] nums, int k) {
        int max = 0;
        int left = 0;

        Map<Integer,Integer> freq = new HashMap<>();

        for(int i = 0;i<nums.length;i++){
            List<Integer> dummy = PrimeFactors(nums[i]);

            for(Integer d:dummy){
                freq.put(d,freq.getOrDefault(d,0)+1);
            }

            while(freq.size()>k){
                List<Integer> leftFactors = PrimeFactors(nums[left]);

                for(Integer d:leftFactors){
                    
                freq.put(d,freq.getOrDefault(d,0)-1);
                
                if(freq.get(d)==0) freq.remove(d);  
                }
                left++;
            }
            max = Math.max(max,i-left+1);
        }
        return max;
    }
}