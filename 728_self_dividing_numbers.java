class Solution {
    public static boolean res(int num, int temp){
        
        while(num!=0){
            int a =num%10;
            
            if(a==0 ||temp%a != 0 ) {
                
                return false;
            
            }
            else{
                num = num/10;
            }
        }
        return true;
    }
    public List<Integer> selfDividingNumbers(int left, int right) {
        List<Integer> l = new ArrayList<>();
        for(int i = left;i<= right;i++){
            if(res(i, i)){
                l.add(i);
            }
                
            }
        
        return l;
    }
}