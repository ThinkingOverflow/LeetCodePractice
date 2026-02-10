package java.org.example.time2;

import java.util.Random;

/**
 * 类描述
 *
 * @author ThinkingOverflow
 * @date 2025/11/12
 */
public class SortAlgorithm {

    /**
     * 快速排序
     * @param arr
     */
    public void quickSort(int[] arr) {
        if(arr==null||arr.length<2){
            return;
        }
        quickSort(arr, 0, arr.length-1);
    }

    private void quickSort(int[] arr, int left, int right) {
        if(left<right){
            int pivot = quickSortPartition(arr, left, right);
            quickSort(arr, left, pivot-1);
            quickSort(arr, pivot+1, right);
        }
    }

    private final Random random = new Random();
    private int quickSortPartition(int[] arr, int left, int right) {
        int randomIndex = left + random.nextInt(right-left+1);
        swap(arr, right, randomIndex);

        int i = left - 1;
        for (int j = left; j < right ; j++) {
            if(arr[j]<arr[right]){
                i++;
                swap(arr, i, j);
            }
        }
        swap(arr, i+1, right);
        return i+1;
    }

    private void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    /**
     * 归并排序
     * @param arr
     */
    public void mergeSort(int[] arr) {
        if(arr==null||arr.length<2){
            return;
        }
        mergeSort(arr, 0, arr.length-1);
    }

    private void mergeSort(int[] arr, int left, int right){
        if(left>=right){
            return;
        }
        int mid = left + (right-left)/2;
        mergeSort(arr, left, mid);
        mergeSort(arr, mid+1, right);
        merge(arr, left, mid, right);
    }

    private void merge(int[] arr, int left, int mid, int right){
        int[] temp = new int[right-left+1];

        int i = left;
        int j = mid+1;
        int tempIndex = 0;

        while(i<=mid && j<=right){
            if(arr[i]<arr[j]){
                temp[tempIndex++] = arr[i++];
            }else{
                temp[tempIndex++] = arr[j++];
            }
        }

        while(i<=mid){
            temp[tempIndex++] = arr[i++];
        }

        while(j<=right){
            temp[tempIndex++] = arr[j++];
        }

        for (int k = 0; k < temp.length; k++) {
            arr[left+k] = temp[k];
        }
    }
}
