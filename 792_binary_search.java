class Solution {
    public int search(int[] arr, int t) {
        int left =0;
        int right = arr.length -1;
        int mid =0;
        while(left<= right){
            mid = (left +(right-left)/2);
            if(arr[mid] == t){
                return mid;
            }
            else if(arr[mid]<t) {
                left = mid+1;
            }
            else{
                right = mid-1;
            }

            }
            return -1;
        }
        
    }