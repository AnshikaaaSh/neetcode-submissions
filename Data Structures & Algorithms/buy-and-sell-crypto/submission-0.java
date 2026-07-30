class Solution {
    public int maxProfit(int[] prices) {
        int left=prices[0];
        int profit=0;
        HashSet<Integer> set=new HashSet<>();
        for(int i=1;i<prices.length;i++){
            if(left>prices[i]) left=prices[i];
            if(prices[i]-left>profit) profit=prices[i]-left;
        }
        return profit;
    }
}
