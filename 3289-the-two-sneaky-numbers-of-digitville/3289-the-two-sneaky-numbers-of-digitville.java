class Solution {
    public int[] getSneakyNumbers(int[] nums) {
        int n=nums.length;
        int result[]=new int[2];
        int k=0;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(nums[i]==nums[j]){
                    result[k++]=nums[i];
                }
            }
        }
        return result;
    }
}