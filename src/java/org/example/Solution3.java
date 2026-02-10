package java.org.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

/**
 * 类描述
 *
 * @author ThinkingOverflow
 * @date 2025/9/24
 */
public class Solution3 {

    public class ListNode {
        int val;
        ListNode next;
        ListNode(int x) {
            val = x;
            next = null;
        }
    }

    public class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode() {}
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    public void quickSort(int[] arr){
        if(arr==null||arr.length<2){
            return;
        }

        quickSortHelper(arr, 0, arr.length-1);
    }

    private void quickSortHelper(int[] arr, int left, int right){
        if(left<right){
            int pivot = findPivot(arr, left, right);
            quickSortHelper(arr, left, pivot-1);
            quickSortHelper(arr, pivot+1, right);
        }
    }

    private final Random random = new Random();
    private int findPivot(int[] arr, int left, int right){
        int compareIndex = left + random.nextInt(right-left+1);
        swap(arr, right, compareIndex);

        int pivot = arr[right];
        int i = left-1;
        for (int j = left; j < right ; j++) {
            if(arr[j] < pivot){
                i++;
                swap(arr, i, j);
            }
        }

        swap(arr, i+1, right);
        return i+1;
    }

    private void swap(int[] arr, int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }


    public List<Integer> partitionLabels(String s) {
        int[] lastPlace = new int[26];
        int length = s.length();

        for (int i = 0; i < length; i++) {
            lastPlace[s.charAt(i)-'a'] = i;
        }

        int start = 0;
        int end = 0;
        List<Integer> res = new ArrayList<>();
        for (int i = 0; i < length; i++) {
            end = Math.max(end, lastPlace[s.charAt(i)-'a']);
            if(i==end){
                res.add(end-start+1);
                start = end+1;
            }
        }
        return res;
    }

    public List<List<String>> solveNQueens(int n) {
        char[][] board = new char[n][n];
        for (char[] chars : board) {
            Arrays.fill(chars, '.');
        }

        boolean[] cols = new boolean[n];
        boolean[] diagLeft = new boolean[2*n-1];
        boolean[] diagRight = new boolean[2*n-1];
        List<List<String>> res = new ArrayList<>();
        backtrack(0, n, res, board, cols, diagLeft, diagRight);
        return res;
    }

    private void backtrack(int row , int n, List<List<String>> res, char[][] board, boolean[] cols, boolean[] diagLeft, boolean[] diagRight) {
        if(row == n){
            List<String> cur = new ArrayList<>();
            for (char[] chars : board) {
                cur.add(new String(chars));
            }
            res.add(cur);
        }

        for (int c = 0; c < n; c++) {
            if(cols[c] || diagLeft[row+c] || diagRight[row-c+n-1]){
                continue;
            }

            board[row][c] = 'Q';
            cols[c] = true;
            diagLeft[row+c] = true;
            diagRight[row-c+n-1] = true;

            backtrack(row+1, n, res, board, cols, diagLeft, diagRight);

            board[row][c] = '.';
            cols[c] = false;
            diagLeft[row+c] = false;
            diagRight[row-c+n-1] = false;
        }
    }

    public static String minWindow(String s, String t) {
        if(s.length() < t.length()){
            return "";
        }

        int[] need = new int[128];
        int requiredNum = 0;
        for (int i = 0; i < t.length(); i++) {
            if(need[t.charAt(i)] == 0){
                requiredNum++;
            }
            need[t.charAt(i)]++;
        }

        int[] have = new int[128];
        int minLength = Integer.MAX_VALUE;
        int minStart = 0;
        int windowStart = 0;
        int validNum = 0;

        for (int windowEnd = 0; windowEnd < s.length(); windowEnd++) {
            char curCh = s.charAt(windowEnd);
            have[curCh]++;
            if(need[curCh]>0 && have[curCh] == need[curCh]){
                validNum++;
            }

            while(validNum==requiredNum && windowStart<=windowEnd){
                int curLength = windowEnd-windowStart+1;
                if(validNum==requiredNum && curLength < minLength){
                    minStart = windowStart;
                    minLength = curLength;
                }
                char preCh = s.charAt(windowStart);
                have[preCh]--;
                if(need[preCh]>0 && have[preCh] < need[preCh]){
                    validNum--;
                }

                windowStart++;
            }
        }
        if(minLength==Integer.MAX_VALUE){
            return  "";
        }
        return s.substring(minStart, minStart+minLength);
    }

    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int m = nums1.length;
        int n = nums2.length;

        if(m>n){
            return findMedianSortedArrays(nums2, nums1);
        }

        int left = 0;
        int right = m;
        int halfLen = (m+n+1)/2;
        while(left<=right){
            int i = left+(right-left)/2;
            int j = halfLen-i;

            int nums1LeftMax = i==0? Integer.MIN_VALUE : nums1[i-1];
            int nums1RightMin = i==m? Integer.MAX_VALUE : nums1[i];
            int nums2LeftMax = j==0? Integer.MIN_VALUE : nums2[j-1];
            int nums2RightMin = j==n? Integer.MAX_VALUE : nums2[j];

            if(nums1LeftMax<=nums2RightMin && nums2LeftMax<=nums1RightMin){
                if((m+n)%2==1){
                    return (double)Math.max(nums1LeftMax, nums2LeftMax);
                }else{
                    return (double)((Math.max(nums1LeftMax,nums2LeftMax)+Math.min(nums1RightMin, nums2RightMin))/2.0);
                }
            }else if(nums1LeftMax>nums2RightMin){
                right = i-1;
            }else{
                left = i+1;
            }
        }
        throw new IllegalArgumentException("input array do not satisfy condition");
    }


    public boolean isPalindrome(ListNode head) {
        if(head==null || head.next==null){
            return true;
        }

        ListNode slow = head;
        ListNode fast = head;
        while(fast.next!=null && fast.next.next!=null){
            slow = slow.next;
            fast = fast.next.next;
        }

        ListNode secondHead = reverse(slow.next);
        ListNode firstHead = head;
        while(secondHead!=null){
            if(firstHead.val != secondHead.val){
                return false;
            }
            firstHead = firstHead.next;
            secondHead = secondHead.next;
        }
        return true;
    }

    private ListNode reverse(ListNode head){
        ListNode pre = null;
        ListNode cur = head;
        while(cur!=null){
            ListNode temp = cur.next;
            cur.next = pre;
            pre = cur;
            cur = temp;
        }
        return pre;
    }

    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode(-1);
        ListNode cur = dummy;

        while(list1!=null && list2!=null){
            if(list1.val < list2.val){
                cur.next = list1;
                list1 = list1.next;
            }else{
                cur.next = list2;
                list2 = list2.next;
            }
            cur = cur.next;
        }

        cur.next = list1==null ? list2 : list1;
        return dummy.next;
    }

}
