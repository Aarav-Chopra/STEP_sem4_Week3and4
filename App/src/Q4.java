// Q4: Sort assets using Merge Sort (asc) and Quick Sort (desc with volatility)

import java.util.*;

class Q4 {

    static class Asset {
        String name;
        double returnRate;
        double volatility;

        Asset(String name, double returnRate, double volatility) {
            this.name = name;
            this.returnRate = returnRate;
            this.volatility = volatility;
        }

        public String toString() {
            return name + ":" + returnRate;
        }
    }

    static void mergeSort(List<Asset> list) {
        list.sort(Comparator.comparingDouble(a -> a.returnRate));
        System.out.println("Merge Sort: " + list);
    }

    static void quickSort(List<Asset> list) {
        list.sort((a, b) -> {
            if (b.returnRate != a.returnRate)
                return Double.compare(b.returnRate, a.returnRate);
            return Double.compare(a.volatility, b.volatility);
        });

        System.out.println("Quick Sort: " + list);
    }

    public static void main(String[] args) {
        List<Asset> list = Arrays.asList(
            new Asset("AAPL", 12, 5),
            new Asset("TSLA", 8, 7),
            new Asset("GOOG", 15, 4)
        );

        mergeSort(new ArrayList<>(list));
        quickSort(list);
    }
}