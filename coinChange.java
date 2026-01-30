import java.util.Arrays;

public class coinChange {
    public static void main(String[] args) {
        int t = 728;
        int[] c = {1, 2, 5, 10};

        int[] dp = new int[t + 1];
        Arrays.fill(dp, Integer.MAX_VALUE);

        dp[0] = 0;

        for (int i = 1; i <= t; i++) {
            for (int coin : c) {
                if (coin <= i && dp[i - coin] != Integer.MAX_VALUE) {
                    dp[i] = Math.min(dp[i], dp[i - coin] + 1);
                }
            }
        }

        System.out.println("Least number of coins = " + dp[t]);
    }
}
