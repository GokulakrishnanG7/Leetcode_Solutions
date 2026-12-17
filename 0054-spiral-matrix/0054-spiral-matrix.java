class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
       ArrayList<Integer> list = new ArrayList<>();
       int r=matrix.length,c=matrix[0].length;
       int minr=0 ,maxr=r-1;
       int minc=0 ,maxc=c-1;
       int size=r*c, count=0;
       while(count<size){
        for(int i=minc;i<=maxc && count<size;i++){
            list.add(matrix[minr][i]);
            count++;
        }
        minr++;

        for(int j=minr;j<=maxr && count<size;j++){
            list.add(matrix[j][maxc]);
            count++;
        }
        maxc--;

        for(int i=maxc;i>=minc && count<size;i--){
            list.add(matrix[maxr][i]);
            count++;
        }
        maxr--;

        for(int j=maxr;j>=minr && count<size;j--){
            list.add(matrix[j][minc]);
            count++;
        }
        minc++;

       }
       return list;
    }
}