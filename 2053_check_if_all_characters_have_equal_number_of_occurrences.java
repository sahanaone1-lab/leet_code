class Solution {
    public boolean areOccurrencesEqual(String s) {
        HashMap<Character,Integer> map = new HashMap<>();
        int a =0;
        for(int i=0;i<s.length();i++){
            char c = s.charAt(i);
            if(map.containsKey(c)){
                map.put(c,map.get(c)+1);
            }
            else{
                map.put(c,1);

            }
        a =map.get(c);

        }
        
       for(char c: map.keySet()){
        if(a != map.get(c)){
            return false;
        }
       }
    return true;
    }
}