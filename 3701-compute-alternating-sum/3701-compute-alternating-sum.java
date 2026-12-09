class Solution {
    public int alternatingSum(int[] nums) {
        int n=nums.length;
        int evenSum=0;
        int oddSum=0;
        for(int i=0;i<n;i++){
            if(i%2==0){
                evenSum+=nums[i];
            }else{
                oddSum+=nums[i];
            }
        }
        int result=evenSum-oddSum;
        return result;
    }
}