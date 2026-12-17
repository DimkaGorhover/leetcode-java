package org.gd.leetcode.p0652;

import org.gd.leetcode.common.LeetCode;
import org.gd.leetcode.common.TreeNode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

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
class StringSolution {

    private final HashMap<HashKey, Integer> hashes = new HashMap<>();
    private final HashMap<Integer, Integer> counts = new HashMap<>();
    private final ArrayList<TreeNode> results = new ArrayList<>();
    private int hashSeed = 1;

    public List<TreeNode> findDuplicateSubtrees(TreeNode root) {
        if (root == null) {
            throw new NullPointerException("root");
        }
        traverse(root.left);
        traverse(root.right);
        return results;
    }

    private int traverse(TreeNode node) {
        if (node == null) {
            return 0;
        }
        int left = traverse(node.left);
        int right = traverse(node.right);
        int hash = hashFor(new HashKey(left, node.val, right));
        var count = counts.compute(hash, (_, prev) -> prev == null ? 1 : prev + 1);
        if (count == 2) {
            results.add(node);
        }
        return hash;
    }

    private int hashFor(HashKey hashKey) {
        return hashes.computeIfAbsent(hashKey, _ -> ++hashSeed);
    }

    record HashKey(int left, int val, int right) {
    }
}
