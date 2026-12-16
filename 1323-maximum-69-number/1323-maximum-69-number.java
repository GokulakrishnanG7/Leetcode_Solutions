class Solution {
    public int maximum69Number (int num) {
       int div=1,add=0;
       while(div<=num){
        int digit=(num%(div*10))/div;
        if(digit==6){
            add=div*3;
        }
        div=div*10;
       }
       return num+add;
    }
}