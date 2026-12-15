class Solution {
    public int countDigits(int num) {
        int count=0,div=1;
        while(div<=num){
            int digit=(num%(div*10))/div;
            if(num%digit==0){
                count++;
            }
            div=div*10;
            
        }
        return count;
    }
}