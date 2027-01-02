import java.util.*;

public class ReconstructItinerary {

    static Map<String, PriorityQueue<String>> graph =
            new HashMap<>();

    static LinkedList<String> itinerary =
            new LinkedList<>();

    static void dfs(String airport) {

        PriorityQueue<String> destinations =
                graph.get(airport);

        while (destinations != null && !destinations.isEmpty()) {

            String nextAirport = destinations.poll();

            dfs(nextAirport);
        }

        itinerary.addFirst(airport);
    }

    static List<String> findItinerary(List<List<String>> tickets) {

        graph.clear();
        itinerary.clear();

        // Build graph using min-priority queues
        for (List<String> ticket : tickets) {

            String from = ticket.get(0);
            String to = ticket.get(1);

            graph.putIfAbsent(from, new PriorityQueue<>());

            graph.get(from).offer(to);
        }

        // Start from JFK
        dfs("JFK");

        return itinerary;
    }

    public static void main(String[] args) {

        List<List<String>> tickets = new ArrayList<>();

        tickets.add(Arrays.asList("JFK", "SFO"));
        tickets.add(Arrays.asList("JFK", "ATL"));
        tickets.add(Arrays.asList("SFO", "ATL"));
        tickets.add(Arrays.asList("ATL", "JFK"));
        tickets.add(Arrays.asList("ATL", "SFO"));

        List<String> result = findItinerary(tickets);

        System.out.println("Reconstructed Itinerary:");

        System.out.println(String.join(" -> ", result));
    }
}