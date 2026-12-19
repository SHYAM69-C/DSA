class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder result = new StringBuilder();
        int n=words.length;

        for(int i=0;i<n;i++){
            result.append(words[i]);
            if(result.toString().equals(s)){
                return true;
            }
            if(result.length()>s.length()){
                return false;
            }
        }
        return false;
    }
}