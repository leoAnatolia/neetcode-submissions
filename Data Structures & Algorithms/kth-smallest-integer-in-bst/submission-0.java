/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    private int count = 0;  // Kaçıncı en küçük elemanda olduğumuzu tutar
    private int result = 0; // Aranan k. en küçük değeri saklar

    public int kthSmallest(TreeNode root, int k) {
        inorder(root, k);
        return result;
    }

    private void inorder(TreeNode node, int k) {
        // Düğüm boşsa veya k. elemanı zaten bulduysak geri dön
        if (node == null || count >= k) {
            return;
        }

        // 1. SOL: Önce daha küçük değerleri bulmak için sol alt ağaca in
        inorder(node.left, k);

        // Sol alt ağaçta hedefe ulaşıldıysa mevcut düğümü işlemeden çık
        if (count >= k) {
            return;
        }

        // 2. KÖK: Sıradaki en küçük düğümü ziyaret et
        count++;
        if (count == k) {
            result = node.val;
            return;
        }

        // 3. SAĞ: Daha büyük değerler için sağ alt ağaca geç
        inorder(node.right, k);
    }
}