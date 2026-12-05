class Solution {
    public int maxSum(int[] arr, int x) {
        int sum = 0;
        int maxsum = 0;
        int left = 0;
        int right = 0;

        while (right < arr.length) {
            sum += arr[right];

            while (sum > x) {
                sum -= arr[left];
                left++;
            }

            maxsum = Math.max(maxsum, sum);
            right++;
        }

        return maxsum;
    }
}