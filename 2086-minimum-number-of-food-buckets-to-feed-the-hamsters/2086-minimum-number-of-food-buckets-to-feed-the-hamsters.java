class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int count = 0;
        int last = -2; // index of the last bucket placed

        for (int i = 0; i < n; i++) {
            if (hamsters.charAt(i) != 'H') continue;

            // Already fed by a bucket on the left
            if (last == i - 1) continue;

            // Prefer the right side (may also feed the next hamster)
            if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                last = i + 1;
                count++;
            }
            // Otherwise fall back to the left side
            else if (i > 0 && hamsters.charAt(i - 1) == '.') {
                last = i - 1;
                count++;
            }
            // No free neighbor on either side
            else {
                return -1;
            }
        }

        return count;
    }
}