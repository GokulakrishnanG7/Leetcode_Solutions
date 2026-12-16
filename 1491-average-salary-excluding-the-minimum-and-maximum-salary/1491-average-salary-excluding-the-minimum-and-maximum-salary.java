class Solution {
    public double average(int[] salary) {
        int max=Integer.MIN_VALUE;
        int min=Integer.MAX_VALUE;
        int sum=0;
        double average=0.00000;
        for(int i:salary){
            sum=sum+i;

            if(i>max){
                max=i;
            }
            if(i<min){
                min=i;
            }
            average=((sum-max)-min)/(double)(salary.length-2);
        }
        return average;
    }
}