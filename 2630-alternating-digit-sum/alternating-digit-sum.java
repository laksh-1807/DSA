class Solution {
    public int alternateDigitSum(int n) {
        String s = String.valueOf(n);
        int ans = 0;
        int sign = 1;
        for (int i = 0; i < s.length(); i++) {
            int digit = s.charAt(i) - '0';
            ans += digit * sign;
            sign *= -1;
        }
        return ans;
    }
}