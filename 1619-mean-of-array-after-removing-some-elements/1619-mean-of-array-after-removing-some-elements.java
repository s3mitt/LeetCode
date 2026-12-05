class Solution {
    public double trimMean(int[] arr) {
        Arrays.sort(arr);
        int n = arr.length;
        int cut = n / 20;

        double sum = 0;
        for (int i = cut; i < n - cut; i++) {
            sum += arr[i];
        }
        return sum / (n - 2 * cut);
    }
}