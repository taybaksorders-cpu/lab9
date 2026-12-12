
import java.util.AbstractMap.SimpleEntry;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;
import java.util.Map;
import java.util.List;
import java.util.Stack;

public class Graph{
   public ArrayList<Vertex> rowVertices;
   public ArrayList<Vertex> columnVertices;
   Stack<String> rowNames;
   Stack<String> columnNames;

   public Graph(){
        this.rowVertices = new ArrayList<>();
        this.columnVertices = new ArrayList<>();
   }

   public Integer getIndex(Vertex vertex){
        if (vertex.type.equals("row")){
            for(Vertex row : rowVertices){
                if (row.name.equals(vertex.name)){
                    return rowVertices.indexOf(row);
                }
            }
        }
        return null;
    }

   public void addVertex(Vertex vertex){
    if (vertex.type.equals("row")){
         for (Vertex col : columnVertices) {
            vertex.entries.add(new SimpleEntry<>(col.name, false));
        }
        rowVertices.add(vertex);
    }
    else if (vertex.type.equals("column")){
        for (Vertex row : rowVertices) {
            vertex.entries.add(new SimpleEntry<>(row.name, false));
        }
        columnVertices.add(vertex);
    }
   }

   public void addEdge(Vertex source, Vertex destination){
    if (this.getIndex(source) != null){
        int sourceInd = this.getIndex(source);
        if (this.getIndex(destination) != null){
            int destInd = this.getIndex(destination);
            rowVertices.get(sourceInd).entries.get(destInd).setValue(true);
        }
        else {
            addVertex(destination);
            addEdge(source, destination);
        }
    }
    else{
        addVertex(source);
        addEdge(source, destination);
    }

   }

    
}
