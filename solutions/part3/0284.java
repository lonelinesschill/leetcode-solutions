class PeekingIterator implements Iterator<Integer> {
    private Iterator<Integer> iterator;
    private Integer next;

    public PeekingIterator(Iterator<Integer> iterator) {
        this.iterator = iterator;

        if (iterator.hasNext()) {
            next = iterator.next();
        }
    }

    public Integer peek() {
        return next;
    }

    @Override
    public Integer next() {
        Integer result = next;

        if (iterator.hasNext()) {
            next = iterator.next();
        } else {
            next = null;
        }

        return result;
    }

    @Override
    public boolean hasNext() {
        return next != null;
    }
}
