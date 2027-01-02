class Solution {
    public int secondHighest(String s) {
        Set<Integer> set = new HashSet<>();

        for (int i=0; i<s.length(); i++) {
            if (Character.isDigit(s.charAt(i))) {
                set.add(s.charAt(i) - '0');
            }
        }
        
        if (set.size() < 2) return -1;

        set.remove(Collections.max(set));
        return Collections.max(set);
    }
}