class Solution {
    public int[] transformArray(int[] nums) {
       int n=nums.length;
       int result[]=new int[n];
       int j=0;
       for(int i=0;i<n;i++){
        if(nums[i]%2==0){
            result[j++]=0;
        }else{
            result[j++]=1;
        }
       }
       Arrays.sort(result);
       return result; 
    }
}