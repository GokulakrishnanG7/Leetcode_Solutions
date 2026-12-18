class Solution {
    public boolean isPalindrome(int x) {
        int original=x;
        int pal=0;
        while(x>0){
            int a=x%10;
            pal=pal*10+a;
            x=x/10;
        }
        return original==pal;
        
    }
}