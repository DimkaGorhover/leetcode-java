package org.gd.leetcode.p0652;

import org.gd.leetcode.common.LeetCode;
import org.gd.leetcode.common.TreeNode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

/**
 * <a href="https://leetcode.com/problems/find-duplicate-subtrees/">LeetCode #652: Find Duplicate Subtrees</a>
 *
 * @author Horkhover Dmytro
 * @since 2026-12-16
 */
@LeetCode(
        name = "Find Duplicate Subtrees",
        difficulty = LeetCode.Level.MEDIUM,
        state = LeetCode.State.DONE,
        tags = {
                LeetCode.Tags.STAFF,
                LeetCode.Tags.HASH_TABLE,
                LeetCode.Tags.TREE,
                LeetCode.Tags.DEPTH_FIRST_SEARCH,
                LeetCode.Tags.BINARY_SEARCH,
        }
)
class Solution {

    private final ArrayList<TreeNode> results = new ArrayList<>();
    private final HashMap<TNode, Integer> table = new HashMap<>();

    public List<TreeNode> findDuplicateSubtrees(TreeNode root) {
        if (root == null) {
            throw new NullPointerException("root");
        }
        traverse(root.left);
        traverse(root.right);
        return results;
    }

    TNode traverse(TreeNode root) {
        if (root == null) {
            return null;
        }

        var left = traverse(root.left);
        var right = traverse(root.right);

        var current = new TNode(root.val, calcHash(left, root, right), left, right);

        int count = table.compute(current, (_, prev) -> prev == null ? 1 : prev + 1);
        if (count == 2) {
            results.add(root);
        }

        return current;
    }

    private static int calcHash(TNode left, TreeNode root, TNode right) {
        int hash = 1;
        if (left != null) {
            hash = hash * 31 + left.hash;
        }
        hash = hash * 31 + root.val;
        if (right != null) {
            hash = hash * 31 + right.hash;
        }
        return hash;
    }

    static class TNode {
        private final int value;
        private final int hash;
        private final TNode left;
        private final TNode right;

        TNode(int value, int hash, TNode left, TNode right) {
            this.value = value;
            this.hash = hash;
            this.left = left;
            this.right = right;
        }

        @Override
        public final boolean equals(Object o) {
            if (!(o instanceof TNode tNode)) return false;
            return value == tNode.value
                    && Objects.equals(left, tNode.left)
                    && Objects.equals(right, tNode.right);
        }

        @Override
        public int hashCode() {
            return hash;
        }
    }
}
