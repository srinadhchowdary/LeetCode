class Solution {
    public List<Integer> largestDivisibleSubset(int[] nums) {

        Arrays.sort(nums);

        int n = nums.length;

        int[] dp = new int[n];
        int[] hash = new int[n];

        Arrays.fill(dp, 1);

        int maxi = 1;
        int lastIndex = 0;

        for (int i = 0; i < n; i++) {
            hash[i] = i;

            for (int prev = 0; prev < i; prev++) {

                if (nums[i] % nums[prev] == 0 &&
                    1 + dp[prev] > dp[i]) {

                    dp[i] = 1 + dp[prev];
                    hash[i] = prev;
                }
            }

            if (dp[i] > maxi) {
                maxi = dp[i];
                lastIndex = i;
            }
        }

        List<Integer> l = new ArrayList<>();

        while (hash[lastIndex] != lastIndex) {
            l.add(nums[lastIndex]);
            lastIndex = hash[lastIndex];
        }

        l.add(nums[lastIndex]);

        Collections.reverse(l);

        return l;
    }
}