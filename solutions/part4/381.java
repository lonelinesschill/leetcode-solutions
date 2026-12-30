import java.util.*;

class RandomizedCollection {

    private Map<Integer, Set<Integer>> map;
    private List<Integer> list;
    private Random rand;

    public RandomizedCollection() {
        map = new HashMap<>();
        list = new ArrayList<>();
        rand = new Random();
    }

    public boolean insert(int val) {
        boolean isNew = !map.containsKey(val);

        map.putIfAbsent(val, new HashSet<>());
        map.get(val).add(list.size());

        list.add(val);

        return isNew;
    }

    public boolean remove(int val) {
        if (!map.containsKey(val) || map.get(val).isEmpty()) {
            return false;
        }

        // index to remove
        int removeIdx = map.get(val).iterator().next();

        int lastIdx = list.size() - 1;
        int lastVal = list.get(lastIdx);

        // remove index of val
        map.get(val).remove(removeIdx);

        if (removeIdx != lastIdx) {
            list.set(removeIdx, lastVal);

            // update moved value indices
            map.get(lastVal).add(removeIdx);
            map.get(lastVal).remove(lastIdx);
        }

        list.remove(lastIdx);

        // clean up empty set (IMPORTANT)
        if (map.get(val).isEmpty()) {
            map.remove(val);
        }

        return true;
    }

    public int getRandom() {
        return list.get(rand.nextInt(list.size()));
    }
}