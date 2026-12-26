class Solution {
    public int[] decode(int[] encoded, int first) {
        int n=encoded.length;
        int result[]=new int[n+1];
        int j=1;
        for(int i=0;i<n;i++){
            result[0]=first;
            result[j]=result[j-1]^encoded[i];
            j++;
        }
        return result;
    }
}