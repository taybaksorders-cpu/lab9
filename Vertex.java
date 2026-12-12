import java.util.Map;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.AbstractMap.SimpleEntry;

public class Vertex {
    public String name;
    public String type; 
    public ArrayList<SimpleEntry<String, Boolean>> entries;

    public Vertex(String name, String type) {
        this.name = name;
        this.type = type;
        this.entries = new ArrayList<>();
    }

     

}