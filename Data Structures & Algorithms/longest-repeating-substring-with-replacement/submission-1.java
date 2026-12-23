class Solution {
    public int characterReplacement(String s, int k) {
        // string s - uppercase chars
        // int k <= s.length, u can relace k chars in s with any letter

        // AABBBAA
        // AAABBBA
        // AABBABA

        // check if one letter has a higher subsequence w same chars - then its length + K
         
        //output to be the longest char strings w same character

        // A, AA, AAA, AAAB... A,AA, AAB, AABA...
        // each: 1. check longest amnt of repeating chars 
        //       2. if (length - 1ANS <= k) {longest < length? longest=length}
        //          return longest 
        //.
        //       O(n^2)
    
        // optimized sol
        // window min size should be = k
        // 1: check longest repeating (min 1)
        // 2: Need to be replaced: length - 1ANS 
        // 3: if 2ANS <=k -> check against the longest so far & right +=1
        // 4: if 2ans > k -> left +=1

        // XYYX, k=2
        int[] counts = new int[26];
        int left = 0;
        int longest = 0;

        for (int right = 0; right < s.length(); right++) {
            counts[s.charAt(right) - 'A']++;

            while ((right - left + 1) - mostFrequent(counts) > k) {
                counts[s.charAt(left) - 'A']--;
                left++;
            }

            longest = Math.max(longest, right - left + 1);
        }

        return longest;
    }

    private int mostFrequent(int[] counts) {
        int most = 0;
        for (int count : counts) {
            most = Math.max(most, count);
        }
        return most;
    }
}
