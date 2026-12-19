package org.gd.leetcode.p0130;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.gd.leetcode.common.ArrayUtils.assertDeepEquals;

/**
 * Test for {@link Solution}
 *
 * @author Horkhover Dmytro
 * @since 2026-12-19
 */
@DisplayName("LeetCode #130: Surrounded Regions")
class SolutionTest {

    private static Stream<Arguments> args() {
        return Stream.of(
                Arguments.of(
                        new char[][]{
                                {'X', 'X', 'X', 'X'},
                                {'X', 'O', 'O', 'X'},
                                {'X', 'X', 'O', 'X'},
                                {'X', 'O', 'X', 'X'}
                        },
                        new char[][]{
                                {'X', 'X', 'X', 'X'},
                                {'X', 'X', 'X', 'X'},
                                {'X', 'X', 'X', 'X'},
                                {'X', 'O', 'X', 'X'}
                        }
                ),
                Arguments.of(
                        new char[][]{{'X'}},
                        new char[][]{{'X'}}
                ),
                Arguments.of(
                        new char[][]{{'O', 'O'}, {'O', 'O'}},
                        new char[][]{{'O', 'O'}, {'O', 'O'}}
                ),
                Arguments.of(
                        new char[][]{
                                {'X', 'O', 'X', 'O', 'X', 'O', 'O', 'O', 'X', 'O'},
                                {'X', 'O', 'O', 'X', 'X', 'X', 'O', 'O', 'O', 'X'},
                                {'O', 'O', 'O', 'O', 'O', 'O', 'O', 'O', 'X', 'X'},
                                {'O', 'O', 'O', 'O', 'O', 'O', 'X', 'O', 'O', 'X'},
                                {'O', 'O', 'X', 'X', 'O', 'X', 'X', 'O', 'O', 'O'},
                                {'X', 'O', 'O', 'X', 'X', 'X', 'O', 'X', 'X', 'O'},
                                {'X', 'O', 'X', 'O', 'O', 'X', 'X', 'O', 'X', 'O'},
                                {'X', 'X', 'O', 'X', 'X', 'O', 'X', 'O', 'O', 'X'},
                                {'O', 'O', 'O', 'O', 'X', 'O', 'X', 'O', 'X', 'O'},
                                {'X', 'X', 'O', 'X', 'X', 'X', 'X', 'O', 'O', 'O'}
                        },
                        new char[][]{
                                {'X', 'O', 'X', 'O', 'X', 'O', 'O', 'O', 'X', 'O'},
                                {'X', 'O', 'O', 'X', 'X', 'X', 'O', 'O', 'O', 'X'},
                                {'O', 'O', 'O', 'O', 'O', 'O', 'O', 'O', 'X', 'X'},
                                {'O', 'O', 'O', 'O', 'O', 'O', 'X', 'O', 'O', 'X'},
                                {'O', 'O', 'X', 'X', 'O', 'X', 'X', 'O', 'O', 'O'},
                                {'X', 'O', 'O', 'X', 'X', 'X', 'X', 'X', 'X', 'O'},
                                {'X', 'O', 'X', 'X', 'X', 'X', 'X', 'O', 'X', 'O'},
                                {'X', 'X', 'O', 'X', 'X', 'X', 'X', 'O', 'O', 'X'},
                                {'O', 'O', 'O', 'O', 'X', 'X', 'X', 'O', 'X', 'O'},
                                {'X', 'X', 'O', 'X', 'X', 'X', 'X', 'O', 'O', 'O'}
                        }
                )
        );
    }

    @ParameterizedTest
    @MethodSource("args")
    @DisplayName("Solve")
    void test_Solve(char[][] board, char[][] expected) {
        new Solution().solve(board);
        assertDeepEquals(expected, board);
    }
}
