class Solution {
    public boolean checkPerfectNumber(int num) {
        int n=1,per=0;
        while(n<num){
            if(num%n==0){
                per+=n;
            }
            n++;
        }
        return per==num;
    }
}