class Solution {
    public boolean isPerfectSquare(int num) {
        int n=0,i=3;
        if(num==1) return true;
        if(num==4) return true;
        while(i<=(num/4)+1){
            if(i*i==num){
                n=i;
            }
            i++;
        }
        return n*n==num;
    }
}