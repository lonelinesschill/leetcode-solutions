import java.util.*;

public class NestedIterator implements Iterator<Integer> {
    private Stack<Iterator<NestedInteger>> stack;

    public NestedIterator(List<NestedInteger> nestedList) {
        stack = new Stack<>();
        stack.push(nestedList.iterator());
    }

    @Override
    public Integer next() {
        hasNext();
        return stack.peek().next().getInteger();
    }

    @Override
    public boolean hasNext() {
        while (!stack.isEmpty()) {
            Iterator<NestedInteger> iterator = stack.peek();

            if (!iterator.hasNext()) {
                stack.pop();
                continue;
            }

            NestedInteger current = iterator.next();

            if (current.isInteger()) {
                List<NestedInteger> single = new ArrayList<>();
                single.add(current);
                stack.push(single.iterator());
                return true;
            }

            stack.push(current.getList().iterator());
        }

        return false;
    }
}
