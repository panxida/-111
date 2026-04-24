import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * White-box tests for Lab1.calcShortestPath using basis path testing.
 *
 * Selected function: calcShortestPath(String word1, String word2)
 * Source code lines: 295-321
 *
 * Control flow graph nodes:
 *   N1:  296     (word1 = word1.toLowerCase)
 *   N2:  297     (if !graph.containsNode(word1))         Decision 1
 *   N3:  298     (return word1 not in graph)
 *   N4:  301     (if word2==null || word2.trim().isEmpty) Decision 2
 *   N5:  302-304 (create allPaths, enter for loop)
 *   N6:  305     (if node.equals(word1))                  Decision 3
 *   N7:  306     (continue)
 *   N8:  308-310 (calcSingleShortestPath + append)
 *   N9:  312     (return allPaths)
 *   N10: 315     (word2 = word2.toLowerCase)
 *   N11: 316     (if !graph.containsNode(word2))         Decision 4
 *   N12: 317     (return word2 not in graph)
 *   N13: 320     (return calcSingleShortestPath)
 *
 * Cyclomatic complexity:
 *   Decision nodes: N2, N4, N6, N11 = 4
 *   V(G) = 4 + 1 = 5
 *
 * Basis paths (5):
 *   Path 1: N1->N2(T)->N3
 *           (word1 not in graph)
 *   Path 2: N1->N2(F)->N4(T)->N5->N6(T)->N7->N5->N9
 *           (word2 empty, loop skips self node)
 *   Path 3: N1->N2(F)->N4(T)->N5->N6(F)->N8->N5->N9
 *           (word2 empty, loop processes non-self node)
 *   Path 4: N1->N2(F)->N4(F)->N10->N11(T)->N12
 *           (word2 not in graph)
 *   Path 5: N1->N2(F)->N4(F)->N10->N11(F)->N13
 *           (both in graph, compute shortest path)
 */
public class Lab1WhiteBoxTest {

  /**
   * Default test graph:
   *   the -> scientist -> carefully -> analyzed -> the, data
   */
  @BeforeEach
  public void setUp() {
    Graph g = new Graph();
    g.addEdge("the", "scientist");
    g.addEdge("scientist", "carefully");
    g.addEdge("carefully", "analyzed");
    g.addEdge("analyzed", "the");
    g.addEdge("analyzed", "data");
    Lab1.setGraph(g);
  }

  // WP1: word1 not in graph
  // Path 1: N1->N2(T)->N3
  @Test
  @DisplayName("WP1: word1 not in graph")
  public void testWord1NotInGraph() {
    String result = Lab1.calcShortestPath("xyz", "the");
    assertEquals(
        "\u5355\u8bcd \"xyz\" \u4e0d\u5728\u56fe\u4e2d\uff01",
        result);
  }

  // WP2: word2 empty, single-node graph (all loop iterations skip self)
  // Path 2: N1->N2(F)->N4(T)->N5->N6(T)->N7->N5->N9
  @Test
  @DisplayName("WP2: word2 empty, single-node graph, loop all skip")
  public void testWord2EmptySingleNode() {
    Graph g = new Graph();
    g.addEdge("a", "a");
    Lab1.setGraph(g);
    String result = Lab1.calcShortestPath("a", "");
    assertTrue(result.contains(
        "\u4ece \"a\" \u5230\u5176\u4ed6\u7ed3\u70b9\u7684\u6700\u77ed\u8def\u5f84:"));
  }

  // WP3: word2 empty, multiple nodes (loop processes non-self nodes)
  // Path 3: N1->N2(F)->N4(T)->N5->N6(F)->N8->N5->N9
  @Test
  @DisplayName("WP3: word2 empty, multiple nodes, compute all paths")
  public void testWord2EmptyMultipleNodes() {
    String result = Lab1.calcShortestPath("the", "");
    assertTrue(result.contains(
        "\u4ece \"the\" \u5230\u5176\u4ed6\u7ed3\u70b9\u7684\u6700\u77ed\u8def\u5f84:"));
    assertTrue(result.contains("scientist"));
  }

  // WP4: word2 not in graph
  // Path 4: N1->N2(F)->N4(F)->N10->N11(T)->N12
  @Test
  @DisplayName("WP4: word2 not in graph")
  public void testWord2NotInGraph() {
    String result = Lab1.calcShortestPath("the", "xyz");
    assertEquals(
        "\u5355\u8bcd \"xyz\" \u4e0d\u5728\u56fe\u4e2d\uff01",
        result);
  }

  // WP5: both words in graph, compute single shortest path
  // Path 5: N1->N2(F)->N4(F)->N10->N11(F)->N13
  @Test
  @DisplayName("WP5: both in graph, shortest path exists")
  public void testBothInGraph() {
    String result = Lab1.calcShortestPath("the", "analyzed");
    assertTrue(result.contains(
        "the -> scientist -> carefully -> analyzed"));
    assertTrue(result.contains("\u957f\u5ea6: 3"));
  }
}
