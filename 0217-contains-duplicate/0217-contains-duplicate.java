class Solution {
    public boolean containsDuplicate(int[] nums) {
        Set<Integer> st = new HashSet<>();
        for( int i : nums){
            st.add(i);
        }
        if(st.size()<nums.length) return true;
        return false;
        
    }
}