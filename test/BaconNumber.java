
import java.io.FileNotFoundException;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import java.util.HashSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.io.File;

public class BaconNumber {
    public Set<String> actors;
    public Set<String> movies;
    Map<String, List<String>> actorMap;
    Map<String, List<String>> movieMap;

    public BaconNumber() {
        this.actors = new HashSet<String>();
        this.movies = new HashSet<String>();
        this.actorMap = new HashMap<String, List<String>>();
        this.movieMap = new HashMap<String, List<String>>();
    }

    public static void main(String[] args) {
        String filename = args[0];
        File file = new File(filename);

        BaconNumber bacon = new BaconNumber();
        Graph matrix = new Graph();

        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] split = line.split("\t");
                String actorString = split[0];
                bacon.actors.add(actorString);
                String movieString = split[1];
                bacon.movies.add(movieString);
                if (!bacon.movieMap.containsKey(movieString)) {
                    bacon.movieMap.put(movieString, new ArrayList<>());
                }
                if (!bacon.actorMap.containsKey(actorString)) {
                    bacon.actorMap.put(actorString, new ArrayList<>());
                }
            }
        } catch (FileNotFoundException e) {
            System.err.println("File not found: " + filename);
        }

        for(String actor : bacon.actors){
            if (!matrix.columnVertices.contains(actor)){
                String name = actor;
                Vertex actvex = new Vertex(name, "column");
                matrix.addVertex(actvex);
            }
        }
    }
}
