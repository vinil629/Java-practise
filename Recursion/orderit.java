import java.util.*;

public class OrderIt {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = Integer.parseInt(sc.nextLine().trim());

        sc.nextLine(); // "shuffled"
        String[] shuffled = new String[N];
        for (int i = 0; i < N; i++)
            shuffled[i] = sc.nextLine();

        sc.nextLine(); // "original"
        String[] original = new String[N];
        for (int i = 0; i < N; i++)
            original[i] = sc.nextLine();

        System.out.println(minOperations(shuffled, original));
    }

    static int minOperations(String[] shuffled, String[] original) {
        int N = shuffled.length;
        // Build index map for original positions
        Map<String, Integer> posMap = new HashMap<>();
        for (int i = 0; i < N; i++) posMap.put(original[i], i);

        // Build index sequence for the shuffled list
        int[] seq = new int[N];
        for (int i = 0; i < N; i++)
            seq[i] = posMap.get(shuffled[i]);

        // Find the longest increasing subsequence (LIS) in seq (which is the same as the LCS here)
        int lisLen = lengthOfLIS(seq);
        return N - lisLen; // Minimum operations required
    }

    static int lengthOfLIS(int[] nums) {
        ArrayList<Integer> lis = new ArrayList<>();
        for (int num : nums) {
            int idx = Collections.binarySearch(lis, num);
            if (idx < 0) idx = -(idx + 1);
            if (idx >= lis.size()) lis.add(num);
            else lis.set(idx, num);
        }
        return lis.size();
    }
}
