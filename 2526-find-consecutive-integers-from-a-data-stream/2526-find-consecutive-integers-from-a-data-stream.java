class DataStream {
    Queue<Integer> q = new ArrayDeque<>();
    HashMap<Integer, Integer> map = new HashMap<>();
    int value;
    int k;

    public DataStream(int value, int k) {
        this.value = value;
        this.k = k;
    }

    public boolean consec(int num) {
        if (q.size() < k - 1) {
            q.add(num);
            map.put(num, map.getOrDefault(num, 0) + 1);
            return false;
        } else if (q.size() == k - 1) {
            q.add(num);
            map.put(num, map.getOrDefault(num, 0) + 1);
            if (map.getOrDefault(value, 0) == k) {
                return true;
            }
            return false;
        } else if (q.size() > k - 1) {
            int removed = q.remove();
            map.put(removed, map.getOrDefault(removed, 0) - 1);
            q.add(num);
            map.put(num, map.getOrDefault(num, 0) + 1);

            if (map.getOrDefault(value, 0) == k) {
                return true;
            }
            else {
                return false;
            }
        }
        return false;
    }
}

/**
 * Your DataStream object will be instantiated and called as such:
 * DataStream obj = new DataStream(value, k);
 * boolean param_1 = obj.consec(num);
 */