class Solution:
    def groupAnagrams(self, strs: List[str]) -> List[List[str]]:
        #anagram - 2 strings with same chars 

        #if anagrams = same string sorted
        #hashmap that maps sorted strings to index values that contains the anagram

        hashmap = {} #hashmap = {"act": [0], "stop": [1, 2]}...
        for i in range(len(strs)):
            sortedText = "".join(sorted(strs[i]))
            
            if(sortedText  in hashmap):
                existingVal = hashmap[sortedText]
                existingVal.append(i)
            else:
                hashmap[sortedText] = [i]
        # {"act": [0,3], stop:[...], }

        output = []

        for key,val in hashmap.items():
            group = []#contians anagrams
            for index in val:
                group.append(strs[index])
            #[act, cat]
            output.append(group)

        return output

        #group all anagrams together 