class Solution {
    public int[][] generateMatrix(int n) {
        int[][] arr= new int[n][n];
        int minr=0, maxr=n-1;
        int minc=0, maxc=n-1;
        int st=n*n, count=1;
        while(count<=st){
            for(int i=minc; i<=maxc && count<=st;i++){
                arr[minr][i]=count;
                count++;
            }
            minr++;

            for(int j=minr; j<=maxr && count<=st;j++){
                arr[j][maxc]=count;
                count++;
            }
            maxc--;

            for(int i=maxc; i>=minc && count<=st;i--){
                arr[maxr][i]=count;
                count++;
            }
            maxr--;

            for(int j=maxr; j>=minr && count<=st;j--){
                arr[j][minc]=count;
                count++;
            }
            minc++;

        }
 
        return arr;
    }
}