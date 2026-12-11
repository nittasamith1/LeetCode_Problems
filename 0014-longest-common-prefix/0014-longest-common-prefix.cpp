class Solution {
public:
    string longestCommonPrefix(vector<string>& strs) {

        string temp = strs[0];

        for (int i = 0; i < strs.size(); i++) {
            int j=0;

            while(j<temp.size() && j<strs[i].size() && temp[j]==strs[i][j]){
                j++;
            }
            temp = temp.substr(0,j);

            if(temp.empty()){
                return "";
            }
        }
        
        return temp;
    }
};