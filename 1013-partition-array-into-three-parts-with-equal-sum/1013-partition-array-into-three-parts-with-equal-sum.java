class Solution {
    public boolean canThreePartsEqualSum(int[] nums) {
        int sum = 0 ;
        int f = 0 ;
        for ( int i : nums){
            sum+=i;
            if ( i != 0){
                f = 1 ;
            }
        }
        if ( f == 0)return true ;
        int c = 0 ;
        if (sum % 3 != 0 ) return false ;
        int check = sum/3;
        int currentsum = 0;
        
        for ( int i = 0 ; i < nums.length ; i++){
            currentsum+= nums[i];
            
            if ( currentsum == check && c < 3){
                c++ ;
                currentsum = 0;
            }
            if ( i == nums.length-1){
                if ( c == 3 && currentsum == 0){
                return true  ;
                }
                else return false ; 
            }
        }
        if ( c == 3 ){
            return true ;
        }
        else return false ;
    }
}