class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
       ArrayList<Integer> list = new ArrayList<>();
       HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<bulbs.size();i++){
            if(map.containsKey(bulbs.get(i))){
                map.put(bulbs.get(i),map.get(bulbs.get(i)) +1);
            }
            else{
                map.put(bulbs.get(i) , 1);
            }
        
       } 
       for(int n:map.keySet()){
            if(map.get(n)%2 !=0){
                list.add(n);
            }
       }
       Collections.sort(list);
        return list;
    }
}