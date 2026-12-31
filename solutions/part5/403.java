import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

class Solution {
    public boolean canCross(int[] stones) {
        // Quick check: the first jump must be 1 unit
        if (stones[1] != 1) {
            return false;
        }

        // Map each stone position to the set of jump sizes that can reach it
        Map<Integer, Set<Integer>> dp = new HashMap<>();
        for (int stone : stones) {
            dp.put(stone, new HashSet<>());
        }

        // Starting at stone 0, the next jump must be 1
        dp.get(0).add(1);

        int lastStone = stones[stones.length - 1];

        for (int stone : stones) {
            for (int jump : dp.get(stone)) {
                int nextPos = stone + jump;

                // Reached the final stone
                if (nextPos == lastStone) {
                    return true;
                }

                // If a stone exists at nextPos, record the next valid jump sizes
                if (dp.containsKey(nextPos)) {
                    if (jump - 1 > 0) {
                        dp.get(nextPos).add(jump - 1);
                    }
                    dp.get(nextPos).add(jump);
                    dp.get(nextPos).add(jump + 1);
                }
            }
        }

        return false;
    }
}
