class Solution {
    public int minDeletion(String s, int k) {
        int[] f = new int[26];

        for (char ch : s.toCharArray()) {
            f[ch - 'a']++;
        }

        Arrays.sort(f);

        int ans = 0;
        for (int i = 0; i < 26 - k; i++) {
            ans += f[i];
        }

        return ans;
    
    }
}