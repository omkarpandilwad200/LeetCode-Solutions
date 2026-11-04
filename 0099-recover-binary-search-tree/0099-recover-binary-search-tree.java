

class Solution {
    public void recoverTree(TreeNode root) {
        TreeNode curr = root;
        TreeNode prev = null;
        TreeNode prepre = null;
        List<TreeNode> arr = new ArrayList<>();

        while (curr != null) {
            if (curr.left != null) {
                // Find pred
                TreeNode pred = curr.left;
                // FIX 1: Fixed the typo loop condition (pred.right != curr instead of pred.right != null twice)
                while (pred.right != null && pred.right != curr) {
                    pred = pred.right;
                }

                if (pred.right == null) {
                    // connect pred with curr
                    pred.right = curr;
                    curr = curr.left;
                } else {
                    // pred.right = curr, unlink
                    pred.right = null;
                    
                    // --- YOUR LOGIC BLOCK ---
                    if (prev != null && prepre != null) {
                        if (prev.val > curr.val && prev.val > prepre.val) arr.add(prev);
                        if (prev.val < curr.val && prev.val < prepre.val) arr.add(prev);
                    } else if (prev != null && prev.val > curr.val) {
                        arr.add(prev);
                    }
                    prepre = prev;
                    prev = curr;
                    // ------------------------
                    
                    curr = curr.right;
                }
            } else {
                // FIX 2: Added the missing standard Morris 'else' block for when curr.left == null
                // --- YOUR LOGIC BLOCK DUPLICATED FOR RIGHT SUBTREE ---
                if (prev != null && prepre != null) {
                    if (prev.val > curr.val && prev.val > prepre.val) arr.add(prev);
                    if (prev.val < curr.val && prev.val < prepre.val) arr.add(prev);
                } else if (prev != null && prev.val > curr.val) {
                    arr.add(prev);
                }
                prepre = prev;
                prev = curr;
                // -----------------------------------------------------
                
                curr = curr.right;
            }
        }

        // FIX 3: Moved your tail checking & swap logic OUTSIDE the while loop.
        // It now runs once after the whole tree has been traversed.
        if (prev != null && prepre != null && prev.val < prepre.val) {
            arr.add(prev);
        }

        // FIX 4: Safety guard to prevent IndexOutOfBoundsException if arr doesn't have 2 elements yet
        if (arr.size() >= 2) {
            TreeNode first = arr.get(0);
            TreeNode second = arr.get(arr.size() - 1); // Get last element in case multiple anomalies were captured
            int temp = first.val;
            first.val = second.val;
            second.val = temp;
        }
    }
}
