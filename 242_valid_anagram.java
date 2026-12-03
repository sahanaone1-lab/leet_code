class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character,Integer> buck = new HashMap<>();
        for(int i=0;i<s.length();i++){
            char c = s.charAt(i);
            if(buck.containsKey(c)){
                buck.put(c,buck.get(c)+1);
            }
            else{
                buck.put(c,1);
            }
        }
        for(int i=0;i<t.length();i++){
            char c = t.charAt(i);
            if(buck.containsKey(c)){
                buck.put(c,buck.get(c)-1);
            }
            else{
                return false;
            }

        }
        for(char n:buck.keySet()){
            if(buck.get(n)!=0){
                return false;
            }

        }
        return true;
    }
}