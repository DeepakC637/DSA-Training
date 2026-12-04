class Solution {
    public int superPow(int a, int[] b) {
        int mod = 1337;
        a %= mod;
        int ans = 1;
        for (int digit : b) {
            ans = (pow(ans, 10, mod) * pow(a, digit, mod)) % mod;
        }
        return ans;
    }
    public int pow(int a, int b, int mod) {
        int result = 1;
        for (int i = 0; i < b; i++) {
            result = (result * a) % mod;
        }
        return result;
    }
}
