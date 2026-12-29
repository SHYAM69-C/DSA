class Solution {
    public int[] findThePrefixCommonArray(int[] A, int[] B) {
        int n=A.length;
        int[]result=new int[n];
        
        int k=0;
        Set<Integer>set=new HashSet<>();
        set.add(A[0]);
        for(int i=0;i<n;i++){
            set.add(A[i]);
                int cnt=0;
            for(int j=0;j<=i;j++){
              if(set.contains(B[j]) ){
                cnt++;
              }
            }
        
        result[k++]=cnt;
       
        }
        
     return result;   
    }
}