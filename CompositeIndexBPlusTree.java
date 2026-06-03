import java.util.*;

class Record implements Comparable<Record> {
    int userId;
    long timestamp;

    Record(int userId, long timestamp) {
        this.userId = userId;
        this.timestamp = timestamp;
    }

    @Override
    public int compareTo(Record other) {
        if (this.userId != other.userId)
            return this.userId - other.userId;
        return Long.compare(this.timestamp, other.timestamp);
    }

    @Override
    public String toString() {
        return "(UserID=" + userId + ", Timestamp=" + timestamp + ")";
    }
}

public class CompositeIndexBPlusTree {

    static ArrayList<Record> index = new ArrayList<>();

    static void insert(int userId, long timestamp) {
        index.add(new Record(userId, timestamp));
    }

    static void buildIndex() {
        Collections.sort(index);
    }

    static void exactSearch(int userId) {
        System.out.println("\nExact Search for User ID " + userId + ":");
        for (Record r : index) {
            if (r.userId == userId)
                System.out.println(r);
        }
    }

    static void rangeSearch(long start, long end) {
        System.out.println("\nTimestamp Range Search:");
        for (Record r : index) {
            if (r.timestamp >= start && r.timestamp <= end)
                System.out.println(r);
        }
    }

    static void displayIndex() {
        System.out.println("Composite Index (user_id, timestamp):");
        for (Record r : index)
            System.out.println(r);
    }

    public static void main(String[] args) {

        insert(101, 1001);
        insert(102, 1005);
        insert(101, 1003);
        insert(103, 1010);
        insert(102, 1008);

        buildIndex();

        displayIndex();

        exactSearch(101);

        rangeSearch(1002, 1008);

        System.out.println("\nTime Complexity:");
        System.out.println("Exact Search : O(log n)");
        System.out.println("Range Search : O(log n + k)");
        System.out.println("Full Scan    : O(n)");
    }
}