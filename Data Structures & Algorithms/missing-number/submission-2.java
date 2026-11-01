class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        
        // 0'dan n'e kadar olan sayıların olması gereken (beklenen) toplamı
        int expectedSum = n * (n + 1) / 2;
        
        // Dizideki sayıların döngü ile hesaplanan gerçek toplamı
        int actualSum = 0;
        for (int num : nums) {
            actualSum += num;
        }
        
        // Aradaki fark bize eksik sayıyı verir
        return expectedSum - actualSum;

        
    }
}
