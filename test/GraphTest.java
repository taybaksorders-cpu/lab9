import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GraphTest {
    @Test
    void addVertices() {
        Graph graph = new Graph();
        Vertex firstColumn = new Vertex("A", "column");
        Vertex secondColumn = new Vertex("B", "column");
        Vertex firstRow = new Vertex("A", "row");
        Vertex secondRow = new Vertex("B", "row");

        graph.addVertex(firstColumn);
        graph.addVertex(secondColumn);
        graph.addVertex(firstRow);
        graph.addVertex(secondRow);

        assertEquals(2, graph.columnVertices.size());
        assertEquals(2, graph.rowVertices.size());
        assertSame(firstColumn, graph.columnVertices.get(0));
        assertSame(secondColumn, graph.columnVertices.get(1));
        assertSame(firstRow, graph.rowVertices.get(0));
        assertSame(secondRow, graph.rowVertices.get(1));

        assertEquals("A", firstRow.entries.get(0).getKey());
        assertFalse(firstRow.entries.get(0).getValue());
        assertEquals("B", firstRow.entries.get(1).getKey());
        assertFalse(firstRow.entries.get(1).getValue());
    }

    @Test
    void addEdge() {
        Graph graph = new Graph();
        Vertex firstColumn = new Vertex("A", "column");
        Vertex secondColumn = new Vertex("B", "column");
        Vertex firstRow = new Vertex("A", "row");
        Vertex secondRow = new Vertex("B", "row");

        graph.addVertex(firstColumn);
        graph.addVertex(secondColumn);
        graph.addVertex(firstRow);
        graph.addVertex(secondRow);

        graph.addEdge(firstRow, secondRow);

        assertFalse(firstRow.entries.get(0).getValue());
        assertTrue(firstRow.entries.get(1).getValue());
        assertFalse(secondRow.entries.get(0).getValue());
        assertFalse(secondRow.entries.get(1).getValue());
    }
}
