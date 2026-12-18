class Solution {
    public int countConsistentStrings(String allowed, String[] words) {
     Set<Character>set=new HashSet<>();
     for(int i=0;i<allowed.length();i++){
        char ch=allowed.charAt(i);
        set.add(ch);
     } 
     int cnt=0;  
     
     for(int i=0;i<words.length;i++){
        String ch1=words[i];
        boolean flag=true;
        for(int j=0;j<ch1.length();j++){
            char ch2=ch1.charAt(j);
            if(!set.contains(ch2)){
                flag=false;
                break;
            }
        }
            if(flag==true){
                cnt++;
            }
        
     }
     return cnt;
    }
}