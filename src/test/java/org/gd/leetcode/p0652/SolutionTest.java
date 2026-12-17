package org.gd.leetcode.p0652;

import lombok.SneakyThrows;
import org.gd.leetcode.common.TreeNode;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test for {@link org.gd.leetcode.p0652.Solution}.
 *
 * @author Horkhover Dmytro
 * @see org.gd.leetcode.p0652.Solution
 * @since 2026-12-16
 */
@DisplayName("LeetCode #652: Find Duplicate Subtrees")
class SolutionTest {

    @Test
    @DisplayName("Test for [1, 2, 3, 4, null, 2, 4, null, null, 4]")
    @SneakyThrows
    void test_findDuplicateSubtrees() {
        var root = TreeNode.of(1, 2, 3, 4, null, 2, 4, null, null, 4);
        var actual = new Solution().findDuplicateSubtrees(root);
        assertNotNull(actual);
        assertEquals(2, actual.size());
    }

    @Test
    @DisplayName("Test for [0, 0, 0, 0, null, null, 0, null, null, null, 0]")
    @SneakyThrows
    void test_adsasd() {
        var root = TreeNode.of(0, 0, 0, 0, null, null, 0, null, null, null, 0);
        var actual = new Solution().findDuplicateSubtrees(root);
        assertNotNull(actual);
        assertEquals(1, actual.size());
    }

    @Test
    @DisplayName("Test for [0, 0, 0, 0, null, null, 0, null, null, 0]")
    @SneakyThrows
    void test_akmsdkmadm() {
        var root = TreeNode.of(0, 0, 0, 0, null, null, 0, null, null, 0);
        var actual = new Solution().findDuplicateSubtrees(root);
        assertNotNull(actual);
        assertEquals(2, actual.size());
    }
}