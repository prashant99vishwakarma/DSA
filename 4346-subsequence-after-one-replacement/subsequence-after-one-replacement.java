
class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        if (n > m) return false;

        int[] prefix = new int[n];
        int[] suffix = new int[n];

        Arrays.fill(prefix, -1);
        Arrays.fill(suffix, -1);

        int j = 0;

        for (int i = 0; i < n; i++) {
            while (j < m && s.charAt(i) != t.charAt(j)) {
                j++;
            }

            if (j < m) {
                prefix[i] = j;
                j++;
            }
        }

        j = m - 1;

        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && s.charAt(i) != t.charAt(j)) {
                j--;
            }

            if (j >= 0) {
                suffix[i] = j;
                j--;
            }
        }

        if (prefix[n - 1] != -1) return true;

        for (int i = 0; i < n; i++) {
            int left = (i == 0) ? -1 : prefix[i - 1];
            int right = (i == n - 1) ? m : suffix[i + 1];

            if ((i == 0 || left != -1) &&
                (i == n - 1 || right != -1) &&
                right - left > 1) {
                return true;
            }
        }

        return false;
    }
}
