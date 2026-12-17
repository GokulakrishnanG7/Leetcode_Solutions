class Solution {
    public int diagonalSum(int[][] mat) {
        int p=0;
        int s=0;
        for(int i=0;i<mat.length;i++){
            for(int j=0;j<mat[0].length;j++){
                if(i==j){
                    p+=mat[i][j];
                }
                if(i+j==mat.length-1 && i!=j){
                    s+=mat[i][j];
                }
            }
        }
        return p+s;

    }
}