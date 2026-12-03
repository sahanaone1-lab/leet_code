class Solution {
    public int firstUniqChar(String s) {
        HashMap<Character,Integer> bucket = new HashMap<>();
        for(int i=0;i<s.length();i++){
            char c = s.charAt(i);
            if(bucket.containsKey(c)){
                bucket.put(c,bucket.get(c)+1);
            }
            else{
                bucket.put(c,1);
            }
        }
        for(int i=0;i<s.length();i++){
            if(bucket.get(s.charAt(i))== 1){
                return i;
            }
            
        }
    return -1;  
    }
}