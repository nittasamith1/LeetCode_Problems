class Solution {
    public boolean Check(int[] arr,int num){
         int numb=0;
         for(int i=0;i<arr.length;i++){
            numb = numb * 10 + arr[i];
        }
        if(numb == 0) return false;

        return num%numb == 0;
    }

    public int divisorSubstrings(int num, int k) {
        List<Integer> dum = new ArrayList<>();
        
        int temp = num;

        while(temp>0){
            int last;
            last = temp%10;
            temp = temp/10;
            dum.add(last);
        }
        Collections.reverse(dum);

        int[] res = new int[k];

        int count=0;

        for(int i=0;i<k;i++){
            res[i]=dum.get(i);
        }
        if(Check(res,num)) count++;

        for(int i=k;i<dum.size();i++){
            int a=0;
           while(a<k-1){
            res[a] = res[a+1];
            a++;
           }
           res[k-1] = dum.get(i);
           
           if(Check(res,num)) count++;
        }
        return count;
    }
}