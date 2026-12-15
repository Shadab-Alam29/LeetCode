class Solution {
    public boolean kLengthApart(int[] nums, int k) {
        int c = 0 ;
        int f = 0 ;
        for( int i : nums ){
            if ( i == 1 && f == 0){
                f = 1 ;
            }
            else if ( f == 1){
            if ( i != 1 ){
                    c++;
            }
            else {
                if ( !(c >= k)){
                    return false ;
                }
                else { 
                    c = 0 ;
                }
            }
        }
        }
        return true  ;
    }
}