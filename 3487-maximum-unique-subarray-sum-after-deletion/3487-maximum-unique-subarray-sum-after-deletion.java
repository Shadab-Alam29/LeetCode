class Solution {
    public int maxSum(int[] nums) {
        int sum = 0;
        int nev_max = Integer.MIN_VALUE;

        HashSet<Integer> set = new HashSet<>();

        for (int i : nums) {
            nev_max = Math.max(nev_max, i);

            if (i > 0 && !set.contains(i)) {
                sum += i;
                set.add(i);
            }
        }
        if (sum == 0) {
            return nev_max;
        }
        return sum;
    }
}