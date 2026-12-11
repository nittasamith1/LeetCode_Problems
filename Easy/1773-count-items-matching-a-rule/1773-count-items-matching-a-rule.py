class Solution:
    def countMatches(self, items: list[list[str]], ruleKey: str, ruleValue: str) -> int:
        items_index = {'type':'0','color':'1','name':'2'}

        check_index = items_index[ruleKey] 
        count = 0
        for i in items:
            if i[int(check_index)] == ruleValue:
                count += 1
        return count       