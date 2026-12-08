class Solution {
    public int maximumPrimeDifference(int[] nums) {
        int first = 0;
        while (!isPrime(nums[first])) {
            first++;
        }
        int last = nums.length - 1;
        while (!isPrime(nums[last])) {
            last--;
        }
        return last - first;
    }
    private boolean isPrime(int x) {
        if (x < 2) {
            return false;
        }
        if (x == 2 || x == 3) {
            return true;
        }
        if (x % 2 == 0 || x % 3 == 0) {
            return false;
        }
        for (int d = 5; d * d <= x; d += 6) {
            if (x % d == 0 || x % (d + 2) == 0) {
               return false;
            }
        }
        return true;
    }
}