class Solution {
    public int[] plusOne(int[] digits) {
        int n = digits.length;
        digits[n - 1]++;
        int carry = digits[n - 1] == 10 ? 1 : 0;
        digits[n - 1] = digits[n - 1] == 10 ? 0 : digits[n - 1];
        int i = n - 2;
        while (i >= 0 && carry == 1) {
            digits[i] = digits[i] == 9 ? 0 : digits[i] + 1;
            carry = digits[i] == 0 ? 1 : 0;
            i--;
        }
        if (carry == 0) {
            return digits;
        } else {
            int[] res = new int[n + 1];
            res[0] = 1;
            return res;
        }
    }
}