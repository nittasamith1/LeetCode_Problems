class Solution {
public:
    int majorityElement(vector<int>& nums) {
        int numb;
        unordered_map<int,int> temp;
        for(int i=0;i<nums.size();i++){
            temp[nums[i]]++;
        }
        int max_=0;
        for(auto i:temp){
            if(i.second>max_){
                max_ = i.second;
                numb = i.first;
            }
        }
        return numb;
    }
};