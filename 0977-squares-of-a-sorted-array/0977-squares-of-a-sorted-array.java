class Solution {
    public int[] sortedSquares(int[] nums) {
        int i=0;
        int j=nums.length-1;
        while(i<=j){
            int temp=(int)Math.pow(nums[i],2);
            nums[i]=(int)Math.pow(nums[j],2);
            nums[j]=temp;
            i++;
            j--;
        }
        Arrays.sort(nums);
      
        return nums;
    }
}