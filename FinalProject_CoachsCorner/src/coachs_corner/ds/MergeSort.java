package coachs_corner.ds;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class MergeSort {

    public static <T> void sort(List<T> list, Comparator<? super T> comparator) {
        if (list.size() <= 1) {
            return;
        }
        List<T> aux = new ArrayList<>(list);
        mergeSort(list, aux, 0, list.size() - 1, comparator);
    }

    private static <T> void mergeSort(List<T> list,
                                      List<T> aux,
                                      int left,
                                      int right,
                                      Comparator<? super T> comparator) {
        if (left >= right) {
            return;
        }
        int mid = (left + right) / 2;
        mergeSort(list, aux, left, mid, comparator);
        mergeSort(list, aux, mid + 1, right, comparator);
        merge(list, aux, left, mid, right, comparator);
    }

    private static <T> void merge(List<T> list,
                                  List<T> aux,
                                  int left,
                                  int mid,
                                  int right,
                                  Comparator<? super T> comparator) {

        // copy to aux
        for (int i = left; i <= right; i++) {
            aux.set(i, list.get(i));
        }

        int i = left;
        int j = mid + 1;
        int k = left;

        while (i <= mid && j <= right) {
            if (comparator.compare(aux.get(i), aux.get(j)) <= 0) {
                // stable: <= keeps left element first
                list.set(k++, aux.get(i++));
            } else {
                list.set(k++, aux.get(j++));
            }
        }

        while (i <= mid) {
            list.set(k++, aux.get(i++));
        }
        // right half leftovers are already in place
    }
}