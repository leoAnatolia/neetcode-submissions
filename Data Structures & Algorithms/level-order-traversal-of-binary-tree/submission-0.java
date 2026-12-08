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
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        
        // Ağaç tamamen boşsa doğrudan boş liste döndür
        if (root == null) {
            return result;
        }

        // BFS için kuyruk (Queue) oluştur ve kök düğümü ekle
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        // Kuyrukta işlenecek düğüm kaldığı sürece devam et
        while (!queue.isEmpty()) {
            // Mevcut katmandaki düğüm sayısını sabitle
            int levelSize = queue.size();
            List<Integer> currentLevel = new ArrayList<>();

            // Sadece bu katmandaki düğümleri sıradan çıkar ve işle
            for (int i = 0; i < levelSize; i++) {
                TreeNode currentNode = queue.poll();
                currentLevel.add(currentNode.val);

                // Soldan sağa sıralama istendiği için önce sol, sonra sağ çocuğu ekle
                if (currentNode.left != null) {
                    queue.offer(currentNode.left);
                }
                if (currentNode.right != null) {
                    queue.offer(currentNode.right);
                }
            }

            // Tamamlanan katmanı ana sonuç listesine ekle
            result.add(currentLevel);
        }

        return result;
    }
}