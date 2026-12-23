
class Solution {
    public long appealSum(String s) {
        int[] last = new int[26];

        Arrays.fill(last, -1);

        long contribution = 0;
        long answer = 0;

        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';

            contribution += i - last[c];

            last[c] = i;

            answer += contribution;
        }

        return answer;
    }
}
