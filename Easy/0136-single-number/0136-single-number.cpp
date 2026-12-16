class Solution {
public:
    int singleNumber(vector<int>& nums) {
        unordered_map<int,int> temp;
        int n;
        for(auto i:nums){
            temp[i]++;
        }
        for(auto i:temp){
            if(i.second == 1){
                n = i.first;
                break;
            }
        }
        return n;
    }
};