class BestProfitStreak {
    public int maxProfitStreak(int[] profits) {
        if (profits == null || profits.length == 0) {
            throw new IllegalArgumentException("Profits array must not be empty.");
        }

        int currentStreak = profits[0];
        int bestStreak = profits[0];

        for (int i = 1; i < profits.length; i++) {
            currentStreak = Math.max(profits[i], currentStreak + profits[i]);
            bestStreak = Math.max(bestStreak, currentStreak);
        }
        return bestStreak;
    }

    public static void main(String[] args) {
        int[] dailyProfits = { -2, 1, -3, 4, -1, 2, 1, -5 };
        BestProfitStreak obj = new BestProfitStreak();
        int result = obj.maxProfitStreak(dailyProfits);
        System.out.println("Best Unbroken Streak Total:" + result);
    }
}
