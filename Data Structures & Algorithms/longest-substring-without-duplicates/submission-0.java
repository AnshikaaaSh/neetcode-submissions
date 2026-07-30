class Solution {
    public int lengthOfLongestSubstring(String s) {
        char[] c=s.toCharArray();
        HashSet<Character> set=new HashSet<>();
        int l=0;
        int ans=0;
        for(int r=0; r<c.length; r++){
            while(set.contains(c[r])){
                set.remove(c[l]);
                l++;
            }
            set.add(c[r]);
            ans=Math.max(ans, r-l+1);
        }
        return ans;
    }
}
