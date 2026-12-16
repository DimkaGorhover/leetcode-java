package org.gd.leetcode.p0654;

import lombok.SneakyThrows;
import org.gd.leetcode.common.TreeNode;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test for {@link org.gd.leetcode.p0654.Solution}.
 *
 * @author Horkhover Dmytro
 * @see org.gd.leetcode.p0654.Solution
 * @since 2026-12-16
 */
@DisplayName("LeetCode #654: Maximum Binary Tree")
class SolutionTest {

    @Test
    @DisplayName("Test case: [3,2,1,6,0,5,4]")
    @SneakyThrows
    void testCase1() {
        int[] nums = new int[]{3, 2, 1, 6, 0, 5, 4};

        var s = new Solution();

        var actual = s.constructMaximumBinaryTree(nums);
        actual.prettyPrint();

        var expected = TreeNode.builder(6)
                .left(
                        TreeNode.builder(3)
                                .right(
                                        TreeNode.builder(2).right(1)
                                )
                )
                .right(
                        TreeNode.builder(5).left(0).right(4)
                )
                .build();

        assertAll(
                () -> assertEquals(expected, actual)
        );
    }

    @Test
    @DisplayName("Test for null input")
    @SneakyThrows
    void testNullInput() {
        var s = new Solution();
        var actual = s.constructMaximumBinaryTree(null);
        assertNull(actual);
    }

    @Test
    @DisplayName("Test for empty array input")
    @SneakyThrows
    void testEmptyInput() {
        var s = new Solution();
        var actual = s.constructMaximumBinaryTree(new int[0]);
        assertNull(actual);
    }
}