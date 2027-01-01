import java.util.*;

class AllOne {

    class Bucket {
        int count;
        Set<String> keys = new HashSet<>();
        Bucket prev, next;

        Bucket(int c) {
            count = c;
        }
    }

    private Bucket head, tail;
    private Map<String, Bucket> map;

    public AllOne() {
        head = new Bucket(0);
        tail = new Bucket(0);
        head.next = tail;
        tail.prev = head;
        map = new HashMap<>();
    }

    public void inc(String key) {
        if (!map.containsKey(key)) {
            if (head.next == tail || head.next.count != 1) {
                insertAfter(head, new Bucket(1));
            }
            head.next.keys.add(key);
            map.put(key, head.next);
        } else {
            Bucket cur = map.get(key);
            Bucket next = cur.next;

            if (next == tail || next.count != cur.count + 1) {
                next = insertAfter(cur, new Bucket(cur.count + 1));
            }

            moveKey(key, cur, next);
        }
    }

    public void dec(String key) {
        Bucket cur = map.get(key);

        if (cur.count == 1) {
            cur.keys.remove(key);
            map.remove(key);
            if (cur.keys.isEmpty()) remove(cur);
            return;
        }

        Bucket prev = cur.prev;

        if (prev == head || prev.count != cur.count - 1) {
            prev = insertAfter(cur.prev, new Bucket(cur.count - 1));
        }

        moveKey(key, cur, prev);
    }

    public String getMaxKey() {
        if (tail.prev == head) return "";
        return tail.prev.keys.iterator().next();
    }

    public String getMinKey() {
        if (head.next == tail) return "";
        return head.next.keys.iterator().next();
    }

    // helpers

    private void moveKey(String key, Bucket from, Bucket to) {
        from.keys.remove(key);
        to.keys.add(key);
        map.put(key, to);

        if (from.keys.isEmpty()) remove(from);
    }

    private Bucket insertAfter(Bucket prev, Bucket node) {
        Bucket next = prev.next;

        prev.next = node;
        node.prev = prev;

        node.next = next;
        next.prev = node;

        return node;
    }

    private void remove(Bucket node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }
}
