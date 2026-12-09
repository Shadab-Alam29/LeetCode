class Solution {
    public int[] numberOfPairs(int[] nums) {
        int i = 0 ;  
        int j = 1 ;
        int ans[] = new int[2];
        Arrays.sort(nums);
        while ( j < nums.length ){
            if ( nums[i] == nums[j]){
                i = i+2 ;
                j = j+2;
                ans[0]++;
            }
            else {
                ans[1]++;
                i++;
                j++;
            }
        }
        if (i < nums.length) {
            ans[1]++;
        }
        return ans ;
    }
}