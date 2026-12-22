class Solution {
    public int unequalTriplets(int[] nums) {
        int ans = 0 ; 
        for(int i = 0 ;i <= nums.length-1;i++){
            for(int j = i+1 ; j <= nums.length-1;j++){
                for(int k = j+1 ; k <= nums.length-1 ; k++){
                    if ((nums[i] != nums[j]) &&(nums[i] != nums[k]) && (nums[j] != nums[k]))
                        ans++;
                }
            }
        }
    return ans ;
        // HashSet<Integer> set = new HashSet<>();
        // int ans = 0 ;
        // for( int i = 0 ; i < nums.length ; i++ ){
        //     for ( int j = i+1 ; j < nums.length ; j++ ){
        //         if ( nums[i] != nums[j]){
        //             set.add(nums[j]);
        //         }
        //     }
        //     int n = set.size();
        //     ans += n*(n-1)/2 ;
        //     set.clear(); 
        // }
        // return ans ;
    } 
}
// example  4 4 2 4 3 5

// 4   2   3 5 = 3 not equal 423 425 435  

//   4 2   3 5 = 3 not equal 423 425 435

//     2 4 3 5 = 3 not equal 243 245 235

//       4 3 5 = 2 not equal 432  
