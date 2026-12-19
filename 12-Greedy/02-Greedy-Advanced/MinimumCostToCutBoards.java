import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.ArrayList;

public class MinimumCostToCutBoards {

    public static int minimumCost(int[] horizontal, int[] vertical) {

        List<Integer> h = new ArrayList<>();
        List<Integer> v = new ArrayList<>();

        for (int cost : horizontal) {
            h.add(cost);
        }

        for (int cost : vertical) {
            v.add(cost);
        }

        // Sort costs in descending order
        Collections.sort(h, Collections.reverseOrder());
        Collections.sort(v, Collections.reverseOrder());

        int horizontalPieces = 1;
        int verticalPieces = 1;

        int i = 0;
        int j = 0;

        int totalCost = 0;

        while (i < h.size() && j < v.size()) {

            if (h.get(i) >= v.get(j)) {

                totalCost += h.get(i) * verticalPieces;
                horizontalPieces++;
                i++;

            } else {

                totalCost += v.get(j) * horizontalPieces;
                verticalPieces++;
                j++;
            }
        }

        while (i < h.size()) {
            totalCost += h.get(i) * verticalPieces;
            i++;
        }

        while (j < v.size()) {
            totalCost += v.get(j) * horizontalPieces;
            j++;
        }

        return totalCost;
    }

    public static void main(String[] args) {

        int[] horizontal = {2, 1, 3, 1, 4};
        int[] vertical = {4, 1, 2};

        System.out.println("Minimum Cutting Cost: "
                + minimumCost(horizontal, vertical));
    }
}