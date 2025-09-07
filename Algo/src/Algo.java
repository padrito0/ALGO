public class Algo {

    public static void main(String[] args) {
        int[] arr = createArray(10000);
        int seed = 9999; // <-- what we're looking for :D

        System.out.println("Searching for: " + seed);

        // Linear Search
        int linearCount = recursiveLinearSearch(arr, seed, 0, 0);
        System.out.println("Linear: " + linearCount);

        // Binary Search
        int binaryCount = binarySearch(arr, seed);
        System.out.println("Binary: " + binaryCount);

        // Jump Search
        int jumpCount = jumpSearch(arr, seed);
        System.out.println("Jump: " + jumpCount);

        // Interpolation Search
        int interpCount = interpolationSearch(arr, seed);
        System.out.println("Interpolation: " + interpCount);
    }

    // Array 1 thru n
    public static int[] createArray(int n) {
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = i + 1;
        }
        return arr;
    }

    // Linear
    public static int recursiveLinearSearch(int[] arr, int target, int index, int count) {
        if (index >= arr.length) return count;       // not found
        count++;
        if (arr[index] == target) return count;      // found
        return recursiveLinearSearch(arr, target, index + 1, count);
    }

    // Binary
    public static int binarySearch(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        int count = 0;

        while (low <= high) {
            count++;
            int mid = (low + high) / 2;
            if (arr[mid] == target) return count;
            if (arr[mid] < target) low = mid + 1;
            else high = mid - 1;
        }
        return count;
    }

    // Jump
    public static int jumpSearch(int[] arr, int target) {
        int n = arr.length;
        int step = (int) Math.sqrt(n);
        int prev = 0;
        int count = 0;

        // Jump around till number
        while (arr[Math.min(step, n) - 1] < target) {
            count++;
            prev = step;
            step += (int) Math.sqrt(n);
            if (prev >= n) return count;
        }

        // Linear search thru block
        while (arr[prev] < target) {
            count++;
            prev++;
            if (prev == Math.min(step, n)) return count;
        }

        count++;
        return count; // Final check
    }

    // Interpolation
    public static int interpolationSearch(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        int count = 0;

        while (low <= high && target >= arr[low] && target <= arr[high]) {
            count++;
            if (low == high) {
                return count;
            }
            int pos = low + ((target - arr[low]) * (high - low)) / (arr[high] - arr[low]);

            if (arr[pos] == target) return count;
            if (arr[pos] < target) low = pos + 1;
            else high = pos - 1;
        }
        return count;
    }
}
