class Solution {
    public int scoresSum(int[] nums) {
        int ans=0;
        for(int num:nums){
            ans+=getScore(num);
        }
        return ans;
    }

    public int getScore(int n) {
    int[] freq = new int[10];

    n = Math.abs(n);

    while (n > 0) {
        int digit = n % 10;
        freq[digit]++;
        n /= 10;
    }

    int score = 0;

    for (int i = 0; i < 10; i++) {
        if (freq[i] >= 2) {
            score += i * freq[i];
        }
    }

    return score;
}
}