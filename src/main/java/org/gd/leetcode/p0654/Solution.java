package org.gd.leetcode.p0654;

import org.gd.leetcode.common.LeetCode;
import org.gd.leetcode.common.TreeNode;

/**
 * <a href="https://leetcode.com/problems/maximum-binary-tree/">LeetCode #654: Maximum Binary Tree</a>
 *
 * @author Horkhover Dmytro
 * @since 2026-12-16
 */
@LeetCode(
        name = "Maximum Binary Tree",
        state = LeetCode.State.DONE,
        difficulty = LeetCode.Level.MEDIUM,
        tags = {
                LeetCode.Tags.STAFF,
                LeetCode.Tags.ARRAY,
                LeetCode.Tags.STACK,
                LeetCode.Tags.TREE,
                LeetCode.Tags.MONOTONIC_STACK,
                LeetCode.Tags.BINARY_TREE,
                LeetCode.Tags.CARTESIAN_TREE,
                LeetCode.Tags.DIVIDE_AND_CONQUER
        }
)
class Solution {

    public TreeNode constructMaximumBinaryTree(int[] nums) {
        if (nums == null) {
            return null;
        }
        return build(nums, 0, nums.length);
    }

    private TreeNode build(int[] nums, int left, int right) {
        if (left >= right) {
            return null;
        }

        int maxPos = findMaxPos(nums, left, right);

        TreeNode node = new TreeNode(nums[maxPos]);

        node.left = build(nums, left, maxPos);
        node.right = build(nums, maxPos + 1, right);

        return node;
    }

    private int findMaxPos(int[] nums, int left, int right) {
        int maxPos = left;
        for (int i = left + 1; i < right; i++) {
            if (nums[i] > nums[maxPos]) {
                maxPos = i;
            }
        }
        return maxPos;
    }
}
