class Solution {
    // Students = 1, 1, 1, 0, 0, 1
    // Sandwiches = 1, 0, 0, 0, 1, 1

    // cnt[0] = 0
    // cnt[1] = 2

    public int countStudents(int[] students, int[] sandwiches) {
        int n = students.length;
        int left = n;

        int[] prefCounts = new int[2];

        for(int i = 0; i < n; i++) {
            prefCounts[students[i]] += 1;
        }

        for (int i = 0; i < n; i++) {
            if (prefCounts[sandwiches[i]] > 0) {
                left--;
                prefCounts[sandwiches[i]] -= 1;
            }
            else {
                break;
            }
        }

        return left;

    }
}