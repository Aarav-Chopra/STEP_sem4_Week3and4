// Q6: Linear search, binary search insertion point, floor and ceiling

class Q6 {

    static void linearSearch(int[] arr, int target) {
        int comparisons = 0;
        for (int x : arr) {
            comparisons++;
            if (x == target) {
                System.out.println("Found with " + comparisons + " comparisons");
                return;
            }
        }
        System.out.println("Not found, comparisons=" + comparisons);
    }

    static void binaryFloorCeil(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        Integer floor = null, ceil = null;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (arr[mid] == target) {
                floor = ceil = arr[mid];
                break;
            } else if (arr[mid] < target) {
                floor = arr[mid];
                low = mid + 1;
            } else {
                ceil = arr[mid];
                high = mid - 1;
            }
        }

        System.out.println("Floor: " + floor + ", Ceil: " + ceil);
    }

    public static void main(String[] args) {
        int[] arr = {10, 25, 50, 100};

        linearSearch(arr, 30);
        binaryFloorCeil(arr, 30);
    }
}