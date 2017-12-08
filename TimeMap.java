import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public final class TimeMap {
    private static final class Entry {
        final int timestamp;
        final String value;

        Entry(int timestamp, String value) {
            this.timestamp = timestamp;
            this.value = value;
        }
    }

    private final Map<String, ArrayList<Entry>> histories = new HashMap<>();

    public void set(String key, String value, int timestamp) {
        ArrayList<Entry> history = histories.computeIfAbsent(key, ignored -> new ArrayList<>());
        if (!history.isEmpty() && timestamp <= history.get(history.size() - 1).timestamp) {
            throw new IllegalArgumentException("Timestamps must increase for each key");
        }
        history.add(new Entry(timestamp, value));
    }

    public String get(String key, int timestamp) {
        ArrayList<Entry> history = histories.get(key);
        if (history == null) return "";
        int low = 0;
        int high = history.size();
        // Find the first entry strictly later than the query.
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (history.get(mid).timestamp <= timestamp) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        return low == 0 ? "" : history.get(low - 1).value;
    }

    public static void main(String[] args) {
        TimeMap store = new TimeMap();
        store.set("status", "draft", 2);
        store.set("status", "ready", 5);
        System.out.println(store.get("status", 4));
        System.out.println(store.get("status", 5));
    }
}
