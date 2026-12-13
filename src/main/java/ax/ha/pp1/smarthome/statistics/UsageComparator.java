package ax.ha.pp1.smarthome.statistics;

import java.util.Comparator;
import java.util.Map;

public class UsageComparator implements Comparator<String> {
    private final Map<String, Integer> counts;

    public UsageComparator(Map<String, Integer> counts) {
        this.counts = counts;
    }
    @Override
    public int compare(String id1, String id2) {
        int count1 = counts.getOrDefault(id1, 0);
        int count2 = counts.getOrDefault(id2, 0);

        int countComparison = Integer.compare(count2, count1);
        if (countComparison != 0) {
            return countComparison;
        }
        return id1.compareTo(id2);
    }
}
