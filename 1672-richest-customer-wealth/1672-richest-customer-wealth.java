class Solution {
    public int maximumWealth(int[][] accounts) {
        int n=accounts.length;
        int max=0;
        for(int[] row: accounts){
            int sum=0;
        
        for(int i:row){
            sum+=i;
        }

        max=Math.max(max,sum);
     }

    return max;
                
    }
}