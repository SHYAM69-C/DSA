class Solution {
    public int minDeletion(String s, int k) {
        int n=s.length();
        Set<Character>set=new HashSet<>();
        int cnt=0;
        int[]freq=new int[26];
        for(int i=0;i<n;i++){
            char c=s.charAt(i);
            freq[c-'a']++;
        }
        Arrays.sort(freq);
        System.out.println(Arrays.toString(freq));
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if(!set.contains(ch)){
                set.add(ch);
                cnt++;
            }
        }
        int d=cnt-k;
        if(d<=0)
         return 0;
    int deletion=0;
    for(int i=0;i<freq.length;i++){
        if(freq[i]>0){
            deletion+=freq[i];
            d--;
        }
        if(d==0){
            return deletion;
        }
    }     
       return d; 
    }
}