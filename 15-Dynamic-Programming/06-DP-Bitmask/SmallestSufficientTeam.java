import java.util.*;

public class SmallestSufficientTeam {
    public static int[] smallestTeam(String[] skills, List<List<String>> people) {
        Map<String, Integer> skillIndex = new HashMap<>();
        for (int i = 0; i < skills.length; i++) {
            skillIndex.put(skills[i], i);
        }

        int states = 1 << skills.length;
        List<List<Integer>> dp = new ArrayList<>(
            Collections.nCopies(states, null)
        );
        dp.set(0, new ArrayList<>());

        for (int i = 0; i < people.size(); i++) {
            int personMask = 0;
            for (String skill : people.get(i)) {
                personMask |= 1 << skillIndex.get(skill);
            }

            for (int mask = states - 1; mask >= 0; mask--) {
                if (dp.get(mask) == null) continue;
                int combined = mask | personMask;

                if (dp.get(combined) == null ||
                    dp.get(mask).size() + 1 < dp.get(combined).size()) {
                    List<Integer> team = new ArrayList<>(dp.get(mask));
                    team.add(i);
                    dp.set(combined, team);
                }
            }
        }

        List<Integer> result = dp.get(states - 1);
        if (result == null) return new int[0];
        return result.stream().mapToInt(Integer::intValue).toArray();
    }

    public static void main(String[] args) {
        String[] skills = {"java", "sql", "angular"};
        List<List<String>> people = Arrays.asList(
            Arrays.asList("java"),
            Arrays.asList("sql"),
            Arrays.asList("java", "angular")
        );
        System.out.println(Arrays.toString(smallestTeam(skills, people)));
    }
}