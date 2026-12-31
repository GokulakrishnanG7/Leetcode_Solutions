class Solution {
    public int findNumbers(int[] nums) {
        int ans=0;
        for(int i : nums){
            int count=0;
            while(i!=0){
            int a=i%10;
            count++;
            i=i/10;
            }
            if(count%2==0){
                ans++;
            }
        }
        return ans;
    }
}