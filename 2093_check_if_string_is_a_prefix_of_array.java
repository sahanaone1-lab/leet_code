class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String soo ="";
        for(int i=0;i<words.length;i++){
            
            soo += words[i];

            if (soo.equals(s)) {
                return true;
            }

            if (soo.length() > s.length()) {
                return false;
            }
        }
        
    return false;  
    }
}