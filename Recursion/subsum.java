import java.util.*;

class subsum {
    public static void main(String args[]) {
        int arr[] = {1, 2, 3, 4, 5};

        List<Integer> list = new ArrayList<>();

        int index = 0;
        int n = arr.length;
        int k = 4;
        int sum = 0;

        subseqsum(arr, list, index, sum, k, n);
    }

    static void subseqsum(int[] arr, List<Integer> list, int index, int sum, int k, int n) {
        // base condition
        if (index == n) {
            if (sum == k) {
                System.out.println(list); // print the subsequence
            }
            return; // must stop recursion here
        }

        // include current element
        list.add(arr[index]);
        subseqsum(arr, list, index + 1, sum + arr[index], k, n);

        // exclude current element
        list.remove(list.size() - 1);
        subseqsum(arr, list, index + 1, sum, k, n);
    }
}
