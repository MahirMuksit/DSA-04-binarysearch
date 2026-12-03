package oy.tol.tra;

public class Algorithms {

    public static <T extends Comparable<T>> void sort(T[] array) {
        for (int pass = 0; pass < array.length - 1; pass++) {
            for (int j = 0; j < array.length - 1 - pass; j++) {
                if (array[j].compareTo(array[j + 1]) > 0) {
                    swap(array, j, j + 1);
                }
            }
        }
    }

    public static <T> void swap(T[] array, int first, int second) {
        T t = array[first];
        array[first] = array[second];
        array[second] = t;
    }

    public static <T> void reverse(T[] array) {
        int i = 0;
        while (i < array.length / 2) {
            swap(array, i, array.length - i - 1);
            i++;
        }
    }

    public static <T extends Comparable<T>> int binarySearch(T aValue, T[] fromArray, int fromIndex, int toIndex) {
        /*int l = fromIndex;
        int r = toIndex;*/

        while (fromIndex <= toIndex) {
            int m = fromIndex + (toIndex - fromIndex) / 2;
            int cmp = aValue.compareTo(fromArray[m]);

            if (cmp == 0) {
                return m;
            } else if (cmp < 0) {
                toIndex = m - 1;
            } else {
                fromIndex = m + 1;
            }
        }
        return -1;
    }

    public static <E extends Comparable<E>> void fastSort(E[] array) {
        quickSort(array, 0, array.length - 1);
    }

    public static <E extends Comparable<E>> void quickSort(E[] array, int begin, int end) {
        if (begin < end) {
            int pivotID = partition(array, begin, end);
            quickSort(array, begin, pivotID - 1);
            quickSort(array, pivotID + 1, end);
        }
    }

    private static <E extends Comparable<E>> int partition(E[] array, int begin, int end) {
        E pivot = array[end];
        int i = (begin - 1);

        for (int j = begin; j < end; j++) {
            if (array[j].compareTo(pivot) <= 0) {
                i++;
                swap(array, i, j);
            }
        }
        swap(array, i + 1, end);
        return i + 1;
    }
}
