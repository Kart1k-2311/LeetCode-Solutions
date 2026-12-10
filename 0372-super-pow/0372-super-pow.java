class Solution {
    public int superPow(int a, int[] b) {
        int ans = 1;
        for (int digit : b) {
            ans = (pow(ans, 10) * pow(a, digit)) % 1337;
        }
        return ans;
    }

    public int pow(int base, int power) {
        int result = 1;
        base %= 1337;

        for (int i = 1; i <= power; i++) {
            result = (result * base) % 1337;
        }

        return result;
    }
}