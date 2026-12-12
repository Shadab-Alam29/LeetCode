// class Solution {
//     public int findBestValue(int[] arr, int target) {
//         int ans = 0;
//         int min = Integer.MAX_VALUE;
//         int max = 0;
//         for (int i : arr) {
//             max = Math.max(max, i);
//         }
//         for (int i = 0; i <= max; i++) {
//             int sum = 0;
//             for (int j = 0; j < arr.length; j++) {
//                 if (arr[j] > i) {
//                     sum += i;
//                 } else {
//                     sum += arr[j];
//                 }
//             }
//             int diff = Math.abs(target - sum);
//             if (diff < min) {
//                 min = diff;
//                 ans = i;
//             }
//         }
//         return ans;
//     }
// }


class Solution {
    public int findBestValue(int[] arr, int target) {
        int low = 0;
        int high = 0;
        for (int i : arr) {
            high = Math.max(high, i);
        }
        int ans = 0;
        int min = Integer.MAX_VALUE ;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int sum = 0;
            for (int i : arr) {
                sum += Math.min(i, mid);
            }
            int diff = Math.abs(target - sum);
            if (diff < min || (diff == min && mid < ans)) {
                min = diff;
                ans = mid;
            }
            if (sum < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return ans;
    }
}
