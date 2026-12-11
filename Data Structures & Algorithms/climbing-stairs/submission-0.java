class Solution {

    // Fibonacci nin degisik hali. Temeli
    // 1 basamak icin 1 yol, 2 basamak icin 2 farkli yol var.
    // n basamak icin
    // yol(n) = yol(n-1) + yol(n-2)
    // formulune dayaniyor 
    public int climbStairs(int n) {
        // 1 veya 2 basamak varsa doğrudan n değerini döndür
        if (n <= 2) {
            return n;
        }

        int twoStepsBefore = 1; // 1. basamağa ulaşma yol sayısı (n - 2)
        int oneStepBefore = 2;  // 2. basamağa ulaşma yol sayısı (n - 1)

        // 3. basamaktan başlayarak n. basamağa kadar hesapla
        for (int i = 3; i <= n; i++) {
            int current = oneStepBefore + twoStepsBefore;
            
            // Değişkenleri bir sonraki basamak için bir adım ileri kaydır
            twoStepsBefore = oneStepBefore;
            oneStepBefore = current;
        }

        return oneStepBefore;
    }
}