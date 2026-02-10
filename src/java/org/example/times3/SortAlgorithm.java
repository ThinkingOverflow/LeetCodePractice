package java.org.example.times3;

import java.util.Random;

/**
 * 类描述
 *
 * @author ThinkingOverflow
 * @date 2026/1/26
 */
public class SortAlgorithm {

    /**
     * 冒泡排序
     * @param arr
     */
    public static void bubbleSort(int[] arr){
        if(arr==null || arr.length==0){
            return;
        }

        int n = arr.length;

        for (int i = 0; i < n-1; i++) {
            boolean swapFlag =  false;
            for (int j = 0; j < n - 1 - i; j++) {
                if(arr[j]>arr[j+1]){
                    swap(arr, j, j+1);
                    swapFlag = true;
                }
            }
            if(!swapFlag){
                break;
            }
        }
    }

    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    /**
     * 选择排序
     * @param arr
     */
    public static void selectionSort(int[] arr){
        if(arr==null || arr.length==0){
            return;
        }
        int n = arr.length;

        for (int i = 0; i <n-1 ; i++) {
            int minIndex = i;
            for (int j = i+1; j < n ; j++) {
                if(arr[j]<arr[minIndex]){
                    minIndex = j;
                }
            }
            swap(arr, i, minIndex);
        }
    }


    public static void quickSort(int[] arr){
        if(arr==null || arr.length<2){
            return;
        }
        int n = arr.length;
        quickSort(arr,0,n-1);
    }

    private static void quickSort(int[] arr, int left , int right){
        if(left<right){
            int pivot = findPivot(arr, left, right);
            quickSort(arr, left, pivot-1);
            quickSort(arr, pivot+1, right);
        }
    }

    public static Random random = new Random();
    private static int findPivot(int[] arr, int left , int right){
        int randomIndex = random.nextInt(right-left+1);
        swap(arr, randomIndex, right);

        int i = left - 1;
        for (int j = left; j < right; j++) {
            if(arr[j]<arr[right]){
                i++;
                swap(arr, i, j);
            }
        }

        swap(arr, i+1, right);
        return i+1;
    }

    public static void mergeSort(int[] arr){
        if(arr==null || arr.length<2){
            return;
        }
        int n = arr.length;

    }

    private static void mergeSort(int[] arr, int left, int right){
        if(left<right){
            int mid = (right-left)/2 + left;
            mergeSort(arr, left ,mid);
            mergeSort(arr, mid+1, right);
            merge(arr, left, mid, right);
        }
    }

    private static void merge(int[] arr, int left, int mid, int right){
        int[] tempArr = new int[right-left+1];

        int indexTemp = 0;
        int leftIndex = left;
        int rightIndex = mid+1;
        while (leftIndex<=mid && rightIndex<=right){
            if(arr[leftIndex]<arr[rightIndex]){
                tempArr[indexTemp++] = arr[leftIndex++];
            }else{
                tempArr[indexTemp++] = arr[rightIndex++];
            }
        }

        while (leftIndex<=mid){
            tempArr[indexTemp++] = arr[leftIndex++];
        }

        while (rightIndex<=right){
            tempArr[indexTemp++] = arr[rightIndex++];
        }

        for (int k = left; k < right; k++) {
            arr[k] = tempArr[k-left];
        }
    }
}
