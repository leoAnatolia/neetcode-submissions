class Solution {
    public int rob(int[] nums) {
        // prev2: İki ev öncesine kadar elde edilebilecek maksimum para (i - 2)
        // prev1: Bir ev öncesine kadar elde edilebilecek maksimum para (i - 1)
        int prev2 = 0;
        int prev1 = 0;

        for (int currentMoney : nums) {
            // Seçenek 1: Şu anki evi soy (prev2 + currentMoney)
            // Seçenek 2: Şu anki evi pas geç (prev1)
            int currentMax = Math.max(prev2 + currentMoney, prev1);

            // Değişkenleri bir sonraki ev için bir adım ileri kaydır
            prev2 = prev1;
            prev1 = currentMax;
        }

        return prev1;
    }
}