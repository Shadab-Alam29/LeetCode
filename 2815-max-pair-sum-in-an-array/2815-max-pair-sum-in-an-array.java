class Solution {
    public int maxSum(int[] nums) {
        int n = nums.length;
        int[][] arr = new int[n][2];

        for (int i = 0; i < n; i++) {
            int val = maxdigit(nums[i]);
            arr[i][0] = nums[i];
            arr[i][1] = val;
        }
        Arrays.sort(arr, (a, b) -> a[1] - b[1]);

        int total_max = -1;
        int max1 = -1;
        int max2 = -1;
        int check = arr[0][1];
        for (int i = 0; i < n; i++) {

            if (arr[i][1] == check) {
                if (arr[i][0] > max1) {
                    max2 = max1;
                    max1 = arr[i][0];
                } 
                else if (arr[i][0] > max2) {
                    max2 = arr[i][0];
                }
            }
            else {
                if (max2 != -1) {
                    total_max = Math.max(total_max, max1 + max2);
                    }
                check = arr[i][1];
                max1 = arr[i][0];
                max2 = -1;
            }
        }
        if (max2 != -1) {
            total_max = Math.max(total_max, max1 + max2);
        }
        return total_max;
    }
    static int maxdigit(int num) {
        int max = 0;
        while (num > 0) {
            int dig = num % 10;
            max = Math.max(max, dig);
            num = num / 10;
        }

        return max;
    }
}