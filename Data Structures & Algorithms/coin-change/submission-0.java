class Solution {
    public int coinChange(int[] coins, int amount) {
        // 0'dan amount'a kadar olan her tutarın en az bozukluk sayısını tutacak dizi
        int[] dp = new int[amount + 1];
        
        // Ulaşılamaz anlamında (amount + 1) ile dolduruyoruz (1'liklerle bile en fazla 'amount' adet gerekir)
        Arrays.fill(dp, amount + 1);
        
        // 0 tutarını oluşturmak için 0 bozukluk gerekir
        dp[0] = 0;

        // 1'den hedef tutara kadar her miktarı tek tek hesapla
        for (int i = 1; i <= amount; i++) {
            // Elimizdeki her bozukluk çeşidini dene
            for (int coin : coins) {
                if (i - coin >= 0) {
                    // Mevcut bozukluğu kullanmak daha az adet sağlıyorsa güncelle
                    dp[i] = Math.min(dp[i], dp[i - coin] + 1);
                }
            }
        }

        // Değer değişmediyse bu tutara ulaşılamıyordur, -1 döndür
        return dp[amount] > amount ? -1 : dp[amount];
    }
}