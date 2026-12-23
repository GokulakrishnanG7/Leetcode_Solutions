class Solution {
    public boolean isSameAfterReversals(int num) {
        int div=1,rev1=0;
        while(div<=num){
            int digit=(num%(div*10)/div);
            rev1=rev1*10+digit;
            div=div*10;
        }
        int siv=1,rev2=0;
        while(siv<=rev1){
            int digit=(rev1%(siv*10)/siv);
            rev2=rev2*10+digit;
            siv=siv*10;
        }
        return rev2==num;
    }
}