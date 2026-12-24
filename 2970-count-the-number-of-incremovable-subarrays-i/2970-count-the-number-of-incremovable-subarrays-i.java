class Solution {
    public int incremovableSubarrayCount(int[] nums) {
        int n = nums.length ;
        int ans = 0 ;
        for ( int i = 0 ; i < n ; i++ ) {
            for ( int j = i ; j < n ; j++ ) {
                boolean flag = true ;
                int prev = -1 ;
                for ( int k = 0 ; k < n ; k++ ) {
                    if (k >= i && k <= j) {
                        continue ;
                    }
                    if ( prev != -1 && nums[prev] >= nums[k] ) {
                        flag = false ;
                        break ;
                    }
                    prev = k ;
                }
                if ( flag ) {
                    ans++ ;
                }
            }
        }
        return ans ;
    }
}