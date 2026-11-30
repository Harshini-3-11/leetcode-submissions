class Solution {
    public int numberOfMatches(int n) {
        int cnt = 0;
        while (n != 1) {
            if (n % 2 == 1) {
                n++;
                cnt--;
            }
            n /= 2;
            cnt += n;
        }
        return cnt;
    }
}