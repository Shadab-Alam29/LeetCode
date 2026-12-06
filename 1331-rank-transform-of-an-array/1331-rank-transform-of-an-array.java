class Solution {
    public int[] arrayRankTransform(int[] arr) {
        HashSet<Integer> set = new HashSet<>();

        for (int i : arr) {
            set.add(i);
        }
        int[] num = new int[set.size()];
        int i = 0;
        for (int x : set) {
            num[i++] = x;
        }
        Arrays.sort(num);
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int j = 0; j < num.length; j++) {
            map.put(num[j], j + 1);
        }
        int[] ans = new int[arr.length];
        for (int j = 0; j < arr.length; j++) {
            ans[j] = map.get(arr[j]);
        }

        return ans;
    }
}