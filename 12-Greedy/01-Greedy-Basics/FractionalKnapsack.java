import java.util.Arrays;
import java.util.Comparator;

public class FractionalKnapsack {

    static class Item {
        int value;
        int weight;

        Item(int value, int weight) {
            this.value = value;
            this.weight = weight;
        }
    }

    public static double fractionalKnapsack(
            int capacity, int[] value, int[] weight) {

        int n = value.length;
        Item[] items = new Item[n];

        for (int i = 0; i < n; i++) {
            items[i] = new Item(value[i], weight[i]);
        }

        Arrays.sort(items, Comparator.comparingDouble(
                item -> -(double) item.value / item.weight));

        double totalValue = 0.0;

        for (Item item : items) {

            if (capacity == 0) {
                break;
            }

            if (item.weight <= capacity) {
                totalValue += item.value;
                capacity -= item.weight;
            } else {
                totalValue += (double) item.value
                        * capacity / item.weight;
                capacity = 0;
            }
        }

        return totalValue;
    }

    public static void main(String[] args) {

        int[] value = {60, 100, 120};
        int[] weight = {10, 20, 30};
        int capacity = 50;

        System.out.println(
                "Maximum value: "
                        + fractionalKnapsack(capacity, value, weight));
    }
}