class Solution {
    public int minDeletion(String s, int k) {
        // creating an hashmap
        int sum=0;
        List<Integer> ad = new ArrayList<>();
        int[] arr = new int[26];
        for(int i=0;i<s.length();i++){
            int a = s.charAt(i)-'a';
            arr[a]++;
        }
        Arrays.sort(arr);
        for(int num:arr){
            if(num>0)
        ad.add(num);
        }
        int size=ad.size();
    
         if(size<=k) return 0;
        int siz=size;
          for(int i=0;i<size;i++){
            if(siz==k){
           
            return sum;}

            else{
            sum+=ad.get(i);
        siz--;
          }
          
          }
return sum;
    }
}