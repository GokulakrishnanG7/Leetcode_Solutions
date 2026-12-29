class Solution {
    public boolean checkGoodInteger(int n) {
        int dsum=0;
        int ssum=0;
        int count=0,div=1;
        while(div<=n){
            int digit=(n%(div*10)/div);
            dsum+=digit;
            ssum+=(int)Math.pow(digit,2);
            div=div*10;
        }
        int ans=ssum-dsum;
        return ans>=50;
    }
}