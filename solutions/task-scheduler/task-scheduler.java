class Solution {
    public int leastInterval(char[] tasks, int n) {
        if (n == 0) {
            return tasks.length;
        }

        int[] freq = new int[26];
        int maxFreq = 0;

        for (char task : tasks) {
            int idx = task - 'A';
            freq[idx]++;
            if (freq[idx] > maxFreq) {
                maxFreq = freq[idx];
            }
        }

        int maxFreqTasks = 0;
        for (int count : freq) {
            if (count == maxFreq) {
                maxFreqTasks++;
            }
        }

        int slotsNeeded = (maxFreq - 1) * (n + 1) + maxFreqTasks;
        return Math.max(tasks.length, slotsNeeded);
    }
}