public class NumberOfProvinces {

    static void dfs(int city, int[][] matrix, boolean[] visited) {

        visited[city] = true;

        for (int i = 0; i < matrix.length; i++) {

            if (matrix[city][i] == 1 && !visited[i]) {
                dfs(i, matrix, visited);
            }
        }
    }

    static int findProvinces(int[][] matrix) {

        int n = matrix.length;

        boolean[] visited = new boolean[n];

        int provinces = 0;

        for (int i = 0; i < n; i++) {

            if (!visited[i]) {

                provinces++;

                dfs(i, matrix, visited);
            }
        }

        return provinces;
    }

    public static void main(String[] args) {

        int[][] matrix = {
            {1, 1, 0},
            {1, 1, 0},
            {0, 0, 1}
        };

        System.out.println("Number of Provinces: "
                + findProvinces(matrix));
    }
}