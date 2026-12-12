class Solution {
    public int countHillValley(int[] nums) {
        ArrayList<Integer> arr = new ArrayList<>();
        arr.add(nums[0]);
    for ( int i : nums){
        if ( arr.get(arr.size()-1) != i){
            arr.add(i);
        }
    }
    int valley = 0 ;
    int hill = 0 ;
        for( int i = 1 ; i < arr.size()-1 ; i++){
            if ( arr.get(i-1) > arr.get(i) && arr.get(i+1) > arr.get(i)){
                valley++;
            }
            else if (arr.get(i-1) < arr.get(i) && arr.get(i+1) < arr.get(i)){
                hill++;
            }
        }
        return hill+valley;
    }
}