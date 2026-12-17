class Solution {
    public int numTriplets(int[] nums1, int[] nums2) {
        Map<Integer, Integer> cnt1 = new HashMap<>();
        Map<Integer, Integer> cnt2 = new HashMap<>();
        
        for (int v : nums1) cnt1.put(v, cnt1.getOrDefault(v, 0) + 1);
        for (int v : nums2) cnt2.put(v, cnt2.getOrDefault(v, 0) + 1);
        
        long ans = 0;
        
        ans += countTriplets(cnt1, cnt2);
        ans += countTriplets(cnt2, cnt1);
        return (int) ans;
    }
    
    private long countTriplets(Map<Integer, Integer> squareMap, Map<Integer, Integer> productMap) {
        long ans = 0;
        
        for (Map.Entry<Integer, Integer> e : squareMap.entrySet()) {
            long a = e.getKey();
            long x = e.getValue();
            long target = a * a;
            
            for (Map.Entry<Integer, Integer> p : productMap.entrySet()) {
                long b = p.getKey();
                long y = p.getValue();
                
                if (target % b != 0) continue;
                
                long c = target / b;
                if (!productMap.containsKey((int) c)) continue;
                
                if (b == c) {
                    ans += x * y * (y - 1);
                } else {
                    ans += x * y * productMap.get((int) c);
                }
            }
        }
        return ans / 2;
    }
}