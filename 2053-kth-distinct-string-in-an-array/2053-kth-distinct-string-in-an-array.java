class Solution {
    public String kthDistinct(String[] arr, int k) {

        HashMap<String, Integer> map = new HashMap<>();

        // Step 1: Count the frequency of each string
        for (String s : arr) {
            if (map.containsKey(s)) {
                map.put(s, map.get(s) + 1);
            } 
            else {
                map.put(s, 1);
            }
        }

        // Step 2: Find the kth distinct string
        for (String s : arr) {
            if (map.get(s) == 1) {
                k--;

                if (k == 0) {
                    return s;
                }
            }
        }

        return "";
    }
}