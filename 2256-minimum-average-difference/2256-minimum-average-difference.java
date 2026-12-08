class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long totalSum=0;

        for(int i=0;i<n;i++){
            totalSum+=nums[i];
        }

        long leftSum=0;
        long rightSum=0;

        int minimumDifference = Integer.MAX_VALUE;
        int resultIndex=-1;

        for(int i=0;i<n;i++){

            leftSum+=nums[i];

            rightSum=totalSum-leftSum;

            int leftCount=i+1;
            int rightCount=n-i-1;

            long leftAverage=leftSum/leftCount;

            long rightAverage=(rightSum==0)?0 :rightSum/rightCount;

            int currentDifference =(int) Math.abs(leftAverage-rightAverage);

            if(currentDifference<minimumDifference){
                minimumDifference=currentDifference;
                resultIndex=i;
            }


        }
        return resultIndex;

    }
}