class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        int n=candies.length;
        List<Boolean>list=new ArrayList<>();
       
       int max=Integer.MIN_VALUE;
       for(int candie:candies){
         max=Math.max(max,candie);
       }
        for(int i=0;i<n;i++){
            
            if((candies[i]+extraCandies)>=max){
                list.add(true);
            }else{
                list.add(false);
            }
        }
        return list;
    }
}