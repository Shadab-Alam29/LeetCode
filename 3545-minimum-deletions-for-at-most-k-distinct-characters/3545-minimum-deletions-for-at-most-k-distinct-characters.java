class Solution {
    public int minDeletion(String s, int k) {
        int n = s.length();
        HashMap<Character,Integer> map = new HashMap<>();
          for (int i = 0; i < n; i++) {
            if (map.containsKey(s.charAt(i))) {
                map.put(s.charAt(i), map.get(s.charAt(i)) + 1);
            } else {
                map.put(s.charAt(i), 1);
            }
        }
        if (map.size() <= k) {
            return 0;
        }
        ArrayList<Integer> list = new ArrayList<>(map.values());
        Collections.sort(list);
        int ans = 0 ;
        for (int i = 0 ; i < list.size()-k ; i++){
            ans+=list.get(i);
        }
        return ans ;
    }
}