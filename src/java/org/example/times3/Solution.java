package java.org.example.times3;

import java.util.*;

/**
 * 类描述
 *
 * @author ThinkingOverflow
 * @date 2025/12/30
 */
public class Solution {

    public class TreeNode {
      int val;
      TreeNode left;
      TreeNode right;
      TreeNode(int x) { val = x; }
  }

    public class ListNode {
      int val;
      ListNode next;
      ListNode() {}
      ListNode(int val) { this.val = val; }
      ListNode(int val, ListNode next) { this.val = val; this.next = next; }
  }

    class Node {
        int val;
        Node next;
        Node random;

        public Node(int val) {
            this.val = val;
            this.next = null;
            this.random = null;
        }
    }

    /**
     * 1. 两数之和
     * @param nums
     * @param target
     * @return
     */
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            if(map.containsKey(target-nums[i])){
                return new int[]{i,map.get(target-nums[i])};
            }
            map.put(nums[i],i);
        }
        return new int[]{};
    }

    /**
     * 字母异位词分组 解法1
     * @param strs
     * @return
     */
    public List<List<String>> groupAnagrams1(String[] strs) {
        List<List<String>> res = new ArrayList<>();
        if(strs==null || strs.length==0){
            return res;
        }

        Map<String, List<String>> saveMap = new HashMap<>();

        for (int i = 0; i < strs.length; i++) {
            char[] charArray = strs[i].toCharArray();
            Arrays.sort(charArray);
            String key = Arrays.toString(charArray);
            saveMap.putIfAbsent(key , new ArrayList<>());
            saveMap.get(key).add(strs[i]);
        }

        for (Map.Entry<String, List<String>> entry : saveMap.entrySet()) {
            res.add(entry.getValue());
        }
        return res;
    }

    public List<List<String>> groupAnagrams2(String[] strs) {
        List<List<String>> res = new ArrayList<>();
        if(strs==null || strs.length==0){
            return res;
        }

        Map<String, List<String>> saveMap = new HashMap<>();

        for (int i = 0; i < strs.length; i++) {
            char[] charArray = strs[i].toCharArray();
            int[] arr = new int[26];
            for (int j = 0; j < charArray.length; j++) {
                arr[charArray[j]-'a']++;
            }

            StringBuilder sb = new StringBuilder();
            for (int j = 0; j < arr.length; j++) {
                if(arr[j]!=0){
                    sb.append((char)(j+'a'));
                    sb.append(arr[j]);
                }
            }

            String key = sb.toString();
            saveMap.putIfAbsent(key , new ArrayList<>());
            saveMap.get(key).add(strs[i]);
        }

        for (Map.Entry<String, List<String>> entry : saveMap.entrySet()) {
            res.add(entry.getValue());
        }
        return res;
    }

    /**
     * 128. 最长连续序列
     * @param nums
     * @return
     */
    public int longestConsecutive(int[] nums) {
        if(nums==null || nums.length==0){
            return 0;
        }

        int result = 0;
        Set<Integer> saveSet = new HashSet<>();
        for (int num : nums) {
            saveSet.add(num);
        }

        //关键点：要对 saveSet 进行遍历而不是 nums 进行遍历，因为 nums 里面会有重复的数字，某些用例可能会超时
        for (int num : saveSet) {
            if(!saveSet.contains(num-1)){
                int next = num+1;
                while(saveSet.contains(next)){
                    next++;
                }
                result = Math.max(next-num, result);
            }
        }
        return result;
    }


    public void moveZeroes(int[] nums) {
        if(nums==null || nums.length==0){
            return;
        }

        int j = 0;
        for (int i = 0; i < nums.length; i++) {
            if(nums[i]!=0){
                swap(nums, i, j++);
            }
        }
    }

    private void swap(int[] arr , int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    /**
     * 11. 盛最多水的容器
     * @param height
     * @return
     */
    public int maxArea(int[] height) {
        if(height==null || height.length==0){
            return 0;
        }

        int maxArea = 0;
        int left = 0;
        int right = height.length-1;
        while(left<right){
            maxArea = Math.max(maxArea, Math.min(height[left], height[right]) * (right-left));
            if(height[left]<height[right]){
                left++;
            }else{
                right--;
            }
        }
        return maxArea;
    }

    /**
     * 15. 三数之和
     * @param nums
     * @return
     */
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        while(nums==null || nums.length<3){
            return res;
        }
        Arrays.sort(nums);

        for (int i = 0; i <= nums.length - 3; i++) {
            if(i>0 && nums[i]==nums[i-1]){
                continue;
            }

            int target = -nums[i];
            int left = i+1;
            int right = nums.length-1;

            while(left<right){
                if(nums[left]+nums[right]==target){
                    res.add(List.of(nums[i], nums[left], nums[right]));

                    do{
                        left++;
                    }while(nums[left]==nums[left-1] && left<right);

                    do{
                        right--;
                    }while(nums[right]==nums[right+1] && left<right);

                }else if(nums[left]+nums[right]>target){
                    right--;
                }else{
                    left++;
                }
            }

        }
        return res;
    }

    /**
     * 3. 无重复字符的最长子串
     * @param s
     * @return
     */
    public int lengthOfLongestSubstring(String s) {
        if(s==null || s.length()==0){
            return 0;
        }

        Map<Character, Integer> map = new HashMap<>();
        int maxLength = 0;
        int left = 0;
        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);
            if(map.containsKey(ch) && map.get(ch)>=left){
                left = map.get(ch)+1;
            }
            map.put(ch, right);
            maxLength = Math.max(maxLength, right-left+1);
        }
        return maxLength;
    }

    /**
     * 438. 找到字符串中所有字母异位词
     * @param s
     * @param p
     * @return
     */
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> res = new ArrayList<>();

        if(s==null || p==null || s.isEmpty() || p.isEmpty() || s.length()<p.length()){
            return res;
        }

        int[] sArr = new int[26];
        int[] pArr = new int[26];

        for (int i = 0; i < p.length(); i++) {
            sArr[s.charAt(i)-'a']++;
            pArr[p.charAt(i)-'a']++;
        }

        if(Arrays.equals(sArr, pArr)){
            res.add(0);
        }

        for (int i = p.length(); i < s.length(); i++) {
            sArr[s.charAt(i-p.length())-'a']--;
            sArr[s.charAt(i)-'a']++;
            if(Arrays.equals(sArr, pArr)){
                res.add(i-p.length()+1);
            }
        }

        return res;
    }

    /**
     * 560. 和为 K 的子数组
     * @param nums
     * @param k
     * @return
     */
    public int subarraySum(int[] nums, int k) {
        if(nums==null || nums.length==0){
            return 0;
        }

        Map<Integer, Integer> map = new HashMap<>();
        map.put(0,1);
        int curSubSum = 0;
        int res = 0;
        for (int i = 0; i < nums.length; i++) {
            curSubSum += nums[i];
            if(map.containsKey(curSubSum-k)){
                res += map.get(curSubSum-k);
            }
            map.put(curSubSum, map.getOrDefault(curSubSum, 0)+1);
        }
        return res;
    }

    /**
     * 42. 接雨水
     * @param height
     * @return
     */
    public int trap(int[] height) {
        if(height==null || height.length<3){
            return 0;
        }

        int water = 0;
        int left = 0;
        int right = height.length-1;
        int leftMax = 0;
        int rightMax = height.length-1;
        while (left<right){
            if(height[left]<height[right]){
                if(height[left]>=height[leftMax]){
                    leftMax = left;
                }else{
                    water += height[leftMax]-height[left];
                }
                left++;
            }else{
                if(height[right]>=height[rightMax]){
                    rightMax = right;
                }else{
                    water += height[rightMax]-height[right];
                }
                right--;
            }
        }
        return water;
    }

    /**
     * 53. 最大子数组和
     * @param nums
     * @return
     */
    public int maxSubArray(int[] nums) {
        if(nums==null || nums.length==0){
            return 0;
        }

        int[] saveArr = new int[nums.length];
        saveArr[0] = nums[0];
        int maxSubArrSum = nums[0];
        for (int i = 1; i < nums.length; i++) {
            if(saveArr[i-1]>0){
                saveArr[i] = saveArr[i-1]+nums[i];
            }else{
                saveArr[i] = nums[i];
            }
            maxSubArrSum = Math.max(saveArr[i], maxSubArrSum);
        }
        return maxSubArrSum;
    }

    /**
     * 239. 滑动窗口最大值
     * @param nums
     * @param k
     * @return
     */
    public int[] maxSlidingWindow(int[] nums, int k) {
        if(nums==null || nums.length<k){
            return new int[]{};
        }

        int[] res = new int[nums.length-k+1];
        Deque<Integer> queue = new ArrayDeque<>();
        int index = 0;
        for (int i = 0; i < nums.length; i++) {
            while(!queue.isEmpty() && nums[queue.getLast()]<nums[i]){
                queue.removeLast();
            }

            queue.addLast(i);

            if(i>k-1 && queue.getFirst()==i-k){
                queue.removeFirst();
            }

            if(i>=k-1){
                res[index++] = nums[queue.getFirst()];
            }
        }
        return res;
    }

    /**
     * 56. 合并区间
     * @param intervals
     * @return
     */
    public int[][] merge(int[][] intervals) {
        if(intervals==null || intervals.length==0 || intervals[0]==null || intervals[0].length==0){
            return new int[0][2];
        }

        Arrays.sort(intervals, (a,b)->{
            return a[0]-b[0];
        });

        List<int[]> tempList = new ArrayList<>();
        for (int[] arr : intervals) {
            if(tempList.isEmpty() || tempList.get(tempList.size()-1)[1]<arr[0]){
                tempList.add(arr);
            }else{
                tempList.get(tempList.size()-1)[1] = Math.max(arr[1],tempList.get(tempList.size()-1)[1]);
            }
        }

        int[][] res = new int[tempList.size()][2];
        for (int i = 0; i < tempList.size(); i++) {
            res[i] = tempList.get(i);
        }
        return res;
    }


    /**
     * 189. 轮转数组
     * @param nums
     * @param k
     */
    public void rotate(int[] nums, int k) {
        if(nums==null || nums.length==0){
            return;
        }

        int times = k%nums.length;
        reverseArr(nums,0,nums.length-times-1);
        reverseArr(nums,nums.length-times, nums.length-1);
        reverseArr(nums, 0 ,nums.length-1 );

    }

    private void reverseArr(int[] nums, int start, int end){
        while(start<end){
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
    }


    /**
     * 238. 除了自身以外数组的乘积
     * @param nums
     * @return
     */
    public int[] productExceptSelf(int[] nums) {
        if(nums==null || nums.length==0){
            return new int[0];
        }

        int[] res = new int[nums.length];
        res[0] = 1;
        for (int i = 1; i < nums.length; i++) {
            res[i] = res[i-1] * nums[i-1];
        }

        int temp = nums[nums.length-1];
        for (int i = nums.length-2; i >=0 ; i--) {
            res[i] = res[i] * temp;
            temp *= nums[i];
        }

        return res;
    }

    /**
     * 41. 缺失的第一个正数
     * @param nums
     * @return
     */
    public int firstMissingPositive(int[] nums) {
        if(nums==null || nums.length==0){
            return 1;
        }

        for (int i = 0; i < nums.length; i++) {
            while(nums[i]!=i+1 && nums[i]>0 && nums[i]<=nums.length && nums[nums[i]-1]!=nums[i]){
                swap(nums, i, nums[i]-1);
            }
        }

        for (int i = 0; i < nums.length; i++) {
            if(nums[i]!=i+1){
                return i+1;
            }
        }
        return nums.length+1;
    }

    /**
     * 206. 反转链表
     * @param head
     * @return
     */
    public ListNode reverseList(ListNode head) {
        ListNode pre = null;
        ListNode mov = head;
        while(mov != null){
            ListNode temp = mov.next;
            mov.next = pre;
            pre = mov;
            mov = temp;
        }
        return pre;
    }

    /**
     * 160. 相交链表
     * @param headA
     * @param headB
     * @return
     */
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        if(headA==null || headB==null){
            return null;
        }

        ListNode mA = headA;
        ListNode mB = headB;
        while(mA!=null || mB!=null){
            if(mA==mB){
                return mA;
            }

            mA = mA==null ? headB : mA.next;
            mB = mB==null ? headA : mB.next;
        }

        return null;
    }


    /**
     * 73. 矩阵置零，解法 1
     * @param matrix
     */
    public void setZeroes1(int[][] matrix) {
        if(matrix==null || matrix.length==0 || matrix[0]==null || matrix[0].length==0){
            return;
        }

        int[] row = new int[matrix.length];
        Arrays.fill(row, 1);
        int[] col = new int[matrix[0].length];
        Arrays.fill(col, 1);

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                if(matrix[i][j]==0){
                    row[i] = 0;
                    col[j] = 0;
                }
            }
        }

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                if(row[i]==0 || col[j]==0){
                    matrix[i][j] = 0;
                }
            }
        }
    }

    public void setZeroes2(int[][] matrix){
        if(matrix==null || matrix.length==0 || matrix[0]==null || matrix[0].length==0){
            return;
        }

        boolean flagRow = false;
        boolean flagCol = false;
        for (int i = 0; i < matrix[0].length; i++) {
            if(matrix[0][i]==0){
                flagRow = true;
                break;
            }
        }

        for (int i = 0; i < matrix.length; i++) {
            if(matrix[i][0]==0){
                flagCol = true;
                break;
            }
        }

        for (int i = 1; i < matrix.length; i++) {
            for (int j = 1; j < matrix[0].length; j++) {
                if(matrix[i][j]==0){
                    matrix[0][j] = 0;
                    matrix[i][0] = 0;
                }
            }
        }

        for (int i = 1; i < matrix.length; i++) {
            for (int j = 1; j < matrix[0].length; j++) {
                if(matrix[0][j] == 0 || matrix[i][0] == 0){
                    matrix[i][j] = 0;
                }
            }
        }

        if(flagRow){
            Arrays.fill(matrix[0], 0);
        }

        if(flagCol){
            for (int i = 0; i < matrix.length; i++) {
                matrix[i][0] = 0;
            }
        }
    }

    /**
     * 240. 搜索二维矩阵 II
     * @param matrix
     * @param target
     * @return
     */
    public boolean searchMatrixII(int[][] matrix, int target) {
        if(matrix==null || matrix.length==0){
            return false;
        }

        int n = matrix.length;
        int m = matrix[0].length;

        int row = 0;
        int col = m-1;
        while(row<n && col>=0){
            if(matrix[row][col]==target){
                return true;
            }else if(matrix[row][col]>target){
                col--;
            }else{
                row++;
            }
        }
        return false;
    }

    /**
     * 54. 螺旋矩阵
     * @param matrix
     * @return
     */
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> res = new ArrayList<>();
        if(matrix==null || matrix.length==0 || matrix[0]==null || matrix[0].length==0){
            return res;
        }

        int left = 0;
        int right = matrix[0].length-1;
        int top = 0;
        int bottom = matrix.length-1;
        while(left<=right && top<=bottom){
            for (int i = left; i <= right ; i++) {
                res.add(matrix[top][i]);
            }
            top++;
            if(top>bottom){
                break;
            }

            for (int j = top; j <= bottom ; j++) {
                res.add(matrix[j][right]);
            }
            right--;
            if(left>right){
                break;
            }

            for (int i = right; i >= left ; i--) {
                res.add(matrix[bottom][i]);
            }
            bottom--;
            if(top>bottom){
                break;
            }

            for (int j = bottom; j >= top ; j--) {
                res.add(matrix[j][left]);
            }
            left++;
            if(left>right){
                break;
            }
        }

        return res;
    }

    /**
     * 48. 旋转图像
     * @param matrix
     */
    public void rotate(int[][] matrix) {
        if(matrix==null || matrix.length==0 || matrix[0]==null || matrix[0].length==0){
            return;
        }

        int n = matrix.length;
        for (int i = 0; i < n/2 ; i++) {
            for (int j = 0; j < (n + 1) / 2; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[n-1-j][i];
                matrix[n-1-j][i] = matrix[n-1-i][n-1-j];
                matrix[n-1-i][n-1-j] = matrix[j][n-1-i];
                matrix[j][n-1-i] = temp;
            }
        }
    }

    /**
     * 234. 回文链表
     * @param head
     * @return
     */
    public boolean isPalindrome(ListNode head) {
        if(head==null){
            return false;
        }

        if(head.next==null){
            return true;
        }

        ListNode dummy = new ListNode(-1);
        dummy.next = head;
        ListNode l1 = dummy;
        ListNode l2 = dummy;
        while(l2!=null && l2.next!=null){
            l1 = l1.next;
            l2 = l2.next.next;
        }

        ListNode tempHead = l1.next;
        l1.next = null;
        ListNode newHead = reverseList(tempHead);
        ListNode oldHead = head;
        while (newHead != null) {
            if (oldHead.val != newHead.val) {
                return false;
            }
                oldHead = oldHead.next;
                newHead = newHead.next;
        }
        return true;
    }

    /**
     * 2. 两数相加
     * @param l1
     * @param l2
     * @return
     */
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        int carry = 0;
        ListNode dummy = new ListNode(-1);
        ListNode mov = dummy;
        while (l1!=null || l2!=null){
            int val1 = l1==null?0:l1.val;
            int val2 = l2==null?0:l2.val;

            int sum = val1 + val2 + carry;
            int curNum = sum%10;
            carry = sum/10;
            ListNode node = new ListNode(curNum);
            mov.next = node;
            mov = node;

            l1 = l1==null?l1:l1.next;
            l2 = l2==null?l2:l2.next;
        }

        if(carry!=0){
            ListNode node = new ListNode(carry);
            mov.next = node;
        }
        return dummy.next;
    }


    /**
     * 141. 环形链表
     * @param head
     * @return
     */
    public boolean hasCycle(ListNode head) {
        if(head==null){
            return false;
        }

        ListNode l1 = head;
        ListNode l2 = head;
        while(l2.next!=null && l2.next.next!=null){
            l1 = l1.next;
            l2 = l2.next.next;

            if(l1==l2){
                return true;
            }
        }
        return false;
    }

    /**
     * 142. 环形链表 II
     * @param head
     * @return
     */
    public ListNode detectCycle(ListNode head) {
        if(head==null){
            return null;
        }

        ListNode l1 = head;
        ListNode l2 = head;
        ListNode meetNode = null;
        while(l2.next!=null && l2.next.next!=null){
            l1 = l1.next;
            l2 = l2.next.next;

            if(l1==l2){
                meetNode = l1;
                break;
            }
        }

        if(meetNode==null){
            return null;
        }

        ListNode l3 = head;
        while(l3!=meetNode){
            l3 = l3.next;
            meetNode = meetNode.next;
        }
        return l3;
    }

    /**
     * 21. 合并两个有序链表
     * @param list1
     * @param list2
     * @return
     */
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        if(list1==null || list2==null){
            return list1==null?list2:list1;
        }

        ListNode dummy = new ListNode(-1);
        ListNode mov = dummy;
        while (list1!=null && list2!=null){
            if(list1.val < list2.val){
                mov.next = list1;
                list1 = list1.next;
            }else{
                mov.next = list2;
                list2 = list2.next;
            }
            mov = mov.next;
        }

        if(list1==null){
            mov.next = list2;
        }else{
            mov.next = list1;
        }
        return dummy.next;
    }

    /**
     * 19. 删除链表的倒数第 N 个结点
     * @param head
     * @param n
     * @return
     */
    public ListNode removeNthFromEnd(ListNode head, int n) {
        if(head==null){
            return head;
        }

        int length = 0;
        ListNode dummy = new ListNode(-1);
        dummy.next = head;
        ListNode mov = dummy;
        while(mov.next!=null){
            length++;
            mov = mov.next;
        }

        if(n>length){
            return head;
        }

        int movDis = length-n;
        mov = dummy;
        while (movDis>0){
            mov = mov.next;
            movDis--;
        }

        ListNode temp = mov.next;
        mov.next = temp.next;
        temp.next = null;

        return dummy.next;
    }

    /**
     * 24. 两两交换链表中的节点
     * @param head
     * @return
     */
    public ListNode swapPairs(ListNode head) {
        if(head==null || head.next==null){
            return head;
        }

        ListNode dummy = new ListNode(-1);
        dummy.next = head;
        ListNode mov = dummy;
        while(mov.next!=null && mov.next.next!=null){
            ListNode nextStart = mov.next.next.next;
            mov.next.next.next = null;
            ListNode temp = mov.next;
            mov.next = temp.next;
            mov.next.next = temp;
            temp.next = nextStart;
            mov = mov.next.next;
        }

        return dummy.next;
    }

    /**
     * 200. 岛屿数量
     * @param grid
     * @return
     */
    public int numIslands(char[][] grid) {
        if(grid==null || grid.length==0 || grid[0]==null || grid[0].length==0){
            return 0;
        }

        int count = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if(grid[i][j]=='1'){
                    recursionNumIslands(grid, i, j);
                    count++;
                }
            }
        }
        return count;
    }

    private void recursionNumIslands(char[][] grid, int x, int y){
        if(x<0 || x>=grid.length || y<0 || y>=grid[0].length || grid[x][y]=='0'){
            return;
        }

        grid[x][y]='0';
        recursionNumIslands(grid, x-1, y);
        recursionNumIslands(grid, x+1, y);
        recursionNumIslands(grid, x, y-1);
        recursionNumIslands(grid, x, y+1);
    }


    /**
     * 138. 随机链表的复制
     * @param head
     * @return
     */
    public Node copyRandomList(Node head) {
        if(head==null){
            return null;
        }

        Node mov = head;
        while(mov!=null){
            Node copyNode = new Node(mov.val);
            copyNode.next = mov.next;
            mov.next = copyNode;
            mov = mov.next.next;
        }

        mov = head;
        while (mov!=null){
            Node copyNode = mov.next;
            if(mov.random!=null){
                copyNode.random = mov.random.next;
            }else{
                copyNode.random = null;
            }

            mov = mov.next.next;
        }

        mov = head;
        Node newHead = mov.next;
        Node tempNode = null;
        while(mov!=null && mov.next!=null){
            tempNode = mov.next;
            mov.next = tempNode.next;
            mov = tempNode;
        }

        return newHead;
    }

    /**
     * 78. 子集
     * @param nums
     * @return
     */
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        subsetsHelper(nums, 0, res, new ArrayList<>());
        return res;
    }

    private void subsetsHelper(int[] nums, int start, List<List<Integer>> res, List<Integer> saveList){
        res.add(new ArrayList<>(saveList));

        for (int i = start; i < nums.length ; i++) {
            saveList.add(nums[i]);
            subsetsHelper(nums, i+1, res, saveList);
            saveList.remove(saveList.size()-1);
        }
    }


    /**
     *
     * 79. 单词搜索
     * @param board
     * @param word
     * @return
     */
    public boolean exist(char[][] board, String word) {
        if(word==null || word.isEmpty()){
            return true;
        }

        boolean[][] used = new boolean[board.length][board[0].length];
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if(existHelper(board, word, 0, i, j, used)){
                    return true;
                }
            }
        }
        return false;
    }

    private boolean existHelper(char[][] board, String word, int wordIndex, int x, int y, boolean[][] used){
        if(x<0 || x>=board.length || y<0 || y>=board[0].length || used[x][y]){
            return false;
        }

        if(board[x][y] == word.charAt(wordIndex)){
            if(wordIndex==word.length()-1){
                return true;
            }
            used[x][y] = true;

            if(existHelper(board, word, wordIndex+1, x+1, y , used) ||
                    existHelper(board, word, wordIndex+1, x-1, y, used) ||
                    existHelper(board, word, wordIndex+1, x, y+1, used) ||
                    existHelper(board, word, wordIndex+1, x, y-1, used)){
                return true;
            }
            used[x][y] = false;
        }
        return false;
    }

    /**
     * 22. 括号生成
     * @param n
     * @return
     */
    public List<String> generateParenthesis(int n) {
        List<List<String>> tempList = new ArrayList<>();
        tempList.add(List.of(""));

        for (int i = 1; i <= n ; i++) {
            List<String> curList = new ArrayList<>();
            for (int j = 0; j < i; j++) {
                List<String> leftList = tempList.get(j);
                List<String> rightList = tempList.get(i - 1 - j);

                for (String left : leftList) {
                    for (String right : rightList) {
                        curList.add("("+left+")"+right);
                    }
                }
            }
            tempList.add(curList);
        }
        return tempList.get(n);
    }

    /**
     * 236. 二叉树的最近公共祖先
     * @param root
     * @param p
     * @param q
     * @return
     */
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if(root==null || root==p || root==q){
            return root;
        }

        TreeNode leftNode = lowestCommonAncestor(root.left, p, q);
        TreeNode rightNode = lowestCommonAncestor(root.right, p, q);
        if(leftNode!=null && rightNode!=null){
            return root;
        }else{
            return leftNode==null?rightNode:leftNode;
        }
    }


    /**
     * 739. 每日温度
     * @param temperatures
     * @return
     */
    public int[] dailyTemperatures(int[] temperatures) {
        if(temperatures==null || temperatures.length==0){
            return new int[0];
        }

        int[] res = new int[temperatures.length];
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = temperatures.length-1; i >= 0 ; i--) {
            while (!stack.isEmpty() && temperatures[i]>=temperatures[stack.peek()]){
                stack.pop();
            }
            if(stack.isEmpty()){
                res[i] = 0;
            }else{
                res[i] = stack.peek()-i;
            }
            stack.push(i);
        }
        return res;
    }

    /**
     * 437. 路径总和 III
     * @param root
     * @param targetSum
     * @return
     */
    int totalPathSum = 0;
    public int pathSum(TreeNode root, int targetSum) {
        Map<Long, Integer> save = new HashMap<>();
        save.put(0L, 1);
        pathSumHelper(root, targetSum, save,0L);

        return totalPathSum;
    }

    private void pathSumHelper(TreeNode root, int targetSum, Map<Long, Integer> save, Long sum){
        if(root==null){
            return;
        }

        sum += root.val;
        totalPathSum += save.getOrDefault(sum-targetSum,0);
        save.put(sum, save.getOrDefault(sum,0)+1);

        pathSumHelper(root.left, targetSum, save, sum);
        pathSumHelper(root.right, targetSum, save, sum);
        save.put(sum, save.get(sum)-1);
    }

    /**
     * 113. 路径总和 II
     * @param root
     * @param targetSum
     * @return
     */
    List<List<Integer>> res = null;
    public List<List<Integer>> pathSum1(TreeNode root, int targetSum) {
        res = new ArrayList<>();
        if(root==null){
            return res;
        }
        pathSum(root, targetSum, new ArrayList<>(), 0L);
        return res;
    }

    private void pathSum(TreeNode root, int targetSum, List<Integer> list, Long sum){
        list.add(root.val);
        sum += root.val;

        if(root.left!=null){
            pathSum(root.left, targetSum, list, sum);
        }
        if(root.right!=null){
            pathSum(root.right, targetSum, list, sum);
        }

        if(root.right==null && root.left==null){
            if(sum==targetSum){
                res.add(new ArrayList<>(list));
            }
        }
        list.remove(list.size()-1);
    }

    /**
     * 199. 二叉树的右视图
     */
    List<Integer> rightView = null;
    int depth = 0;
    public List<Integer> rightSideView(TreeNode root) {
        rightView = new ArrayList<>();
        rightSideViewHelper(root);
        return rightView;
    }

    private void rightSideViewHelper(TreeNode root){
        if(root==null){
            return;
        }

        int curNum = root.val;
        if(rightView.size()<depth+1){
            rightView.add(curNum);
        }
        depth++;
        rightSideViewHelper(root.right);
        rightSideViewHelper(root.left);
        depth--;
    }

    /**
     * 139. 单词拆分
     * @param s
     * @param wordDict
     * @return
     */
    public boolean wordBreak(String s, List<String> wordDict) {
        if(wordDict==null || wordDict.isEmpty()){
            return false;
        }

        Set<String> wordDictSet = new HashSet<>(wordDict);
        boolean[] dp = new boolean[s.length()+1];
        dp[0] = true;

        for (int i = 1; i <= s.length() ; i++) {
            for (int j = 0; j < i ; j++) {
                if(dp[j] && wordDictSet.contains(s.substring(j,i))){
                    dp[i] = true;
                    break;
                }
            }
        }
        return dp[s.length()];
    }

    /**
     * 组合总和
     */
    List<List<Integer>> combinationList = null;
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        combinationList = new ArrayList<>();
        if(candidates==null || candidates.length==0){
            return combinationList;
        }

        combinationSumHelper(candidates, target, new ArrayList<>(), 0);
        return combinationList;
    }

    private void combinationSumHelper(int[] candidates, int target, List<Integer> save, int index){
        if(target==0){
            combinationList.add(new ArrayList<>(save));
            return;
        }

        if(target<0){
            return;
        }

        for (int i = index; i < candidates.length ; i++) {
            save.add(candidates[i]);
            combinationSumHelper(candidates, target-candidates[i], save, i);
            save.remove(save.size()-1);
        }
    }

    /**
     * 46. 全排列
     * @param nums
     * @return
     */
    List<List<Integer>> permuteRes = null;
    public List<List<Integer>> permute(int[] nums) {
        permuteRes = new ArrayList<>();
        if(nums==null || nums.length==0){
            return permuteRes;
        }
        permuteHelper(nums, new HashSet<>(), new ArrayList<>());
        return permuteRes;
    }

    private void permuteHelper(int[] nums, Set<Integer> saveSet, List<Integer> list){
        if(saveSet.size()==nums.length){
            permuteRes.add(new ArrayList<>(list));
            return;
        }

        for (int i = 0; i < nums.length; i++) {
            if(saveSet.contains(nums[i])){
                continue;
            }
            list.add(nums[i]);
            saveSet.add(nums[i]);
            permuteHelper(nums,saveSet,list);
            saveSet.remove(nums[i]);
            list.remove(list.size()-1);
        }
    }

    /**
     * 300. 最长递增子序列
     * @param nums
     * @return
     */
    public int lengthOfLIS(int[] nums) {
        if(nums==null || nums.length==0){
            return 0;
        }

        int maxLength = 1;
        int[] dp = new int[nums.length];
        Arrays.fill(dp,1);
        for (int i = 1; i < nums.length; i++) {
            for (int j = 0; j < i; j++) {
                if(nums[i]>nums[j]){
                    dp[i] = Math.max(dp[i], dp[j]+1);
                    maxLength = Math.max(maxLength, dp[i]);
                }
            }
        }

        return maxLength;
    }

    /**
     * 148. 排序链表
     * @param head
     * @return
     */
    public ListNode sortList(ListNode head) {
        if(head==null || head.next==null){
            return head;
        }

        ListNode slow = head;
        ListNode fast = head;
        while (fast.next!=null && fast.next.next!=null){
            slow = slow.next;
            fast = fast.next.next;
        }

        ListNode newHead = slow.next;
        slow.next = null;
        ListNode l1 = sortList(head);
        ListNode l2 = sortList(newHead);
        return mergeListNode(l1, l2);
    }

    private ListNode mergeListNode(ListNode l1, ListNode l2){
        ListNode dummy = new ListNode(-1);
        ListNode mov = dummy;

        while(l1!=null && l2!=null){
            if(l1.val<l2.val){
                mov.next = l1;
                l1 = l1.next;
            }else{
                mov.next = l2;
                l2 = l2.next;
            }
            mov = mov.next;
        }

        if(l1!=null){
            mov.next = l1;
        }else{
            mov.next = l2;
        }
        return dummy.next;
    }

    /**
     * 198. 打家劫舍
     * @param nums
     * @return
     */
    public int rob(int[] nums) {
        if(nums.length==0){
            return 0;
        }

        if(nums.length==1){
            return nums[0];
        }

        int[] dp = new int[nums.length+1];
        dp[1] = nums[0];
        for(int i=2; i<=nums.length; i++){
            dp[i] = Math.max(dp[i-2]+nums[i-1], dp[i-1]);
        }
        return dp[nums.length];
    }

    /**
     * 102. 二叉树的层序遍历
     * @param root
     * @return
     */
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> res = new ArrayList<>();
        if(root==null){
            return res;
        }

        Deque<TreeNode> queue = new ArrayDeque<>();
        queue.addLast(root);

        while (!queue.isEmpty()){
            int size = queue.size();

            List<Integer> list = new ArrayList<>();
            while(size>0){
                TreeNode curNode = queue.removeFirst();
                size--;
                list.add(curNode.val);

                if(curNode.left!=null){
                    queue.addLast(curNode.left);
                }
                if(curNode.right!=null){
                    queue.addLast(curNode.right);
                }
            }
            res.add(list);
        }
        return res;
    }

    /**
     * 131. 分割回文串
     * @param s
     * @return
     */
    public List<List<String>> partition(String s) {
        List<List<String>> res = new ArrayList<>();
        if(s==null || s.isEmpty()){
            return res;
        }

        int n = s.length();
        boolean[][] dp = new boolean[n][n];

        for (int i = 0; i < n; i++) {
            dp[i][i] = true;
        }

        for (int i = 0; i < n - 1; i++) {
            if(s.charAt(i)==s.charAt(i+1)){
                dp[i][i+1] = true;
            }
        }

        for (int i = 2; i <= n-1 ; i++) {
            for (int j = 0; j < n-i; j++) {
                dp[j][j+i] = dp[j+1][j+i-1] && s.charAt(j)==s.charAt(j+i);
            }
        }
        partitionHelper(res, 0, new ArrayList<>(), dp, n, s);
        return res;
    }


    private void partitionHelper(List<List<String>> res, int start, List<String> temp, boolean[][] dp, int n, String s){
        if(start>=n){
            res.add(new ArrayList<>(temp));
            return;
        }

        for (int end = start; end < n ; end++) {
            if(dp[start][end]){
                temp.add(s.substring(start, end+1));
                partitionHelper(res,end+1, temp, dp, n , s);
                temp.remove(temp.size()-1);
            }
        }
    }


    /**
     * 74. 搜索二维矩阵(与240对比，这里使用二分法，时间复杂度 O(logm+logn)，比240解法 O(m+n) 更优
     * @param matrix
     * @param target
     * @return
     */
    public boolean searchMatrix(int[][] matrix, int target) {
        if(matrix==null || matrix.length==0 || matrix[0]==null || matrix[0].length==0){
            return false;
        }

        int x = 0;
        int y = matrix.length * matrix[0].length-1;
        while(x<=y){
            int mid = (y-x)/2 + x;
            int realX = mid/matrix[0].length;
            int realY = mid%matrix[0].length;
            if(matrix[realX][realY]==target){
                return true;
            }else if(matrix[realX][realY]>target){
                y = mid-1;
            }else{
                x = mid+1;
            }
        }
        return false;
    }

    /**
     * 55. 跳跃游戏
     * @param nums
     * @return
     */
    public boolean canJump(int[] nums) {
        if(nums==null || nums.length==0){
            return true;
        }
        int maxDis = 0;
        for (int i = 0; i < nums.length && i<=maxDis; i++) {
            maxDis = Math.max(maxDis, nums[i]+i);
        }
        return maxDis>=nums.length-1;
    }

    /**
     * 45. 跳跃游戏 II
     * @param nums
     * @return
     */
    public int jump(int[] nums) {
        if(nums==null || nums.length==0){
            return 0;
        }

        int maxDis = 0;
        int times = 0;
        int curDis = 0;
        int index = 0;
        while(maxDis<nums.length-1){
            curDis = maxDis;
            while (index<=curDis){
                maxDis = Math.max(nums[index]+index, maxDis);
                index++;
            }
            times++;
        }
        return times;
    }

    /**
     * 75. 颜色分类 （关键）
     * @param nums
     */
    public void sortColors(int[] nums) {
        if(nums==null || nums.length==0){
            return;
        }

        int left = 0;
        int right = nums.length-1;
        int mid = 0;
        while(mid<=right){
            if(nums[mid]==0){
                swap(nums, mid, left);
                mid++;
                left++;
            }else if(nums[mid]==1){
                mid++;
            }else{
                swap(nums, mid, right);
                right--;
            }
        }
    }

    /**
     * 98. 验证二叉搜索树 （关键）
     * @param root
     * @return
     */
    public boolean isValidBST(TreeNode root) {
        return isValidBST(root, Long.MAX_VALUE, Long.MIN_VALUE);
    }

    private boolean isValidBST(TreeNode root, long upper, long lower){
        if(root==null){
            return true;
        }

        if(root.val>=upper || root.val<=lower){
            return false;
        }

        return isValidBST(root.left, root.val, lower)&&isValidBST(root.right, upper, root.val);
    }


    /**
     * 62. 不同路径
     * @param m
     * @param n
     * @return
     */
    public int uniquePaths(int m, int n) {
        int[][] dp = new int[m][n];

        for (int i = 0; i < n; i++) {
            dp[0][i] = 1;
        }

        for (int i = 0; i < m; i++) {
            dp[i][0] = 1;
        }

        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                dp[i][j] = dp[i-1][j] + dp[i][j-1];
            }
        }
        return dp[m-1][n-1];
    }

    /**
     * 215. 数组中的第K个最大元素 （关键）
     * @param nums
     * @param k
     * @return
     */
    Random random = new Random();
    public int findKthLargest(int[] nums, int k) {
        return findKthLargest(nums, k ,0, nums.length-1);
    }

    public int findKthLargest(int[] nums, int k, int left, int right) {
        int pivot = findKthLargestPivot(nums, left, right);
        if(pivot==nums.length-k){
            return nums[pivot];
        }else if(pivot>nums.length-k){
            return findKthLargest(nums, k, left, pivot-1);
        }else{
            return findKthLargest(nums, k, pivot+1, right);
        }
    }

    private int findKthLargestPivot(int[] nums, int left, int right){
        int randomIndex = random.nextInt(right-left+1)+left;
        swap(nums, randomIndex, right);

        int pivotNum = nums[right];
        int i = left-1;
        int mov = left;
        while (mov<right){
            if(nums[mov]<pivotNum){
                i++;
                swap(nums, i, mov);
            }
            mov++;
        }
        swap(nums, i+1, right);
        return i+1;
    }

    /**
     * 994. 腐烂的橘子 （重要）
     * @param grid
     * @return
     */
    public int orangesRotting(int[][] grid) {
        if(grid==null || grid.length==0 || grid[0]==null || grid[0].length==0){
            return -1;
        }

        Deque<int[]> queue = new ArrayDeque<>();
        int fresh = 0;
        int m = grid.length;
        int n = grid[0].length;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if(grid[i][j]==1){
                    fresh++;
                }
                if(grid[i][j]==2){
                    queue.addLast(new int[]{i,j,0});
                }
            }
        }

        int maxTimes = 0;
        int[][] dirs = {{0,1},{1,0},{-1,0},{0,-1}};
        while (!queue.isEmpty()){
            int[] curArr = queue.removeFirst();
            int i = curArr[0];
            int j = curArr[1];
            int times = curArr[2];

            maxTimes = Math.max(maxTimes, times);
            for (int[] dir : dirs) {
                int newI = i+dir[0];
                int newJ = j+dir[1];

                if(newI>=0 && newI<m && newJ>=0 && newJ<n && grid[newI][newJ]==1){
                    fresh--;
                    grid[newI][newJ]=2;
                    queue.addLast(new int[]{newI, newJ, times+1});
                }
            }
        }

        if(fresh>0){
            return -1;
        }
        return maxTimes;
    }

    /**
     * 64. 最小路径和
     * @param grid
     * @return
     */
    public int minPathSum(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int[][] dp = new int[m][n];
        dp[0][0] = grid[0][0];
        for (int i = 1; i < n; i++) {
            dp[0][i] = dp[0][i-1]+grid[0][i];
        }

        for (int j = 1; j < m; j++) {
            dp[j][0] = dp[j-1][0] + grid[j][0];
        }

        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                dp[i][j] = Math.min(dp[i-1][j], dp[i][j-1]) + grid[i][j];
            }
        }

        return dp[m-1][n-1];
    }

    /**
     * 207. 课程表 （重要）
     * @param numCourses
     * @param prerequisites
     * @return
     */
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> list = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) {
            list.add(new ArrayList<>());
        }

        //用于记录课程入度的数组
        int[] courseArr = new int[numCourses];
        for (int[] arr : prerequisites) {
            int preCourse = arr[1];
            int curCourse = arr[0];
            list.get(preCourse).add(curCourse);
            courseArr[curCourse]++;
        }

        Deque<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < courseArr.length; i++) {
            if(courseArr[i]==0){
                queue.addLast(i);
            }
        }

        int count = 0;
        while (!queue.isEmpty()){
            Integer zeroCourse = queue.removeFirst();
            List<Integer> zeroCourseList = list.get(zeroCourse);
            count++;
            for (Integer corCourser : zeroCourseList) {
                courseArr[corCourser]--;
                if(courseArr[corCourser]==0){
                    queue.addLast(corCourser);
                }
            }
        }

        return count==numCourses;
    }

    /**
     * 230. 二叉搜索树中第 K 小的元素 （关键）
     */
    int overallK = 0;
    public int kthSmallest(TreeNode root, int k) {
        this.overallK = k;
        List<Integer> saveList = new ArrayList<>();
        kthSmallestHelper(root,saveList);
        return saveList.get(k-1);
    }

    private void kthSmallestHelper(TreeNode root, List<Integer> saveList){
        if(root==null){
            return;
        }

        kthSmallestHelper(root.left,saveList);
        if(saveList.size()>=overallK){
            return;
        }
        saveList.add(root.val);
        if(saveList.size()>=overallK){
            return;
        }
        kthSmallestHelper(root.right,saveList);
    }

    /**
     * 347. 前 K 个高频元素 （关键）
     * 大顶堆实现，时间复杂度 O(NlogK)，空间复杂度 O(N)
     * @param nums
     * @param k
     * @return
     */
    public int[] topKFrequent(int[] nums, int k) {
        int[] res = new int[k];
        if(nums==null || nums.length==0){
            return res;
        }

        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a,b)-> b[1]-a[1]);
        Map<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            map.put(num, map.getOrDefault(num,0)+1);
        }

        for (Integer key : map.keySet()) {
            Integer count = map.get(key);
            maxHeap.offer(new int[]{key,count});
        }

        for (int i = 0; i < k; i++) {
            if(!maxHeap.isEmpty()){
                res[i] = maxHeap.poll()[0];
            }
        }

        return res;
    }


    /**
     * 17. 电话号码的字母组合
     * @param digits
     * @return
     */
    public List<String> letterCombinations(String digits) {
        List<String> res = new ArrayList<>();
        if(digits==null || digits.isEmpty()){
            return res;
        }

        Map<Character,String> map = new HashMap<>();
        map.put('2',"abc");
        map.put('3',"def");
        map.put('4',"ghi");
        map.put('5',"jkl");
        map.put('6',"mno");
        map.put('7',"pqrs");
        map.put('8',"tuv");
        map.put('9',"wxyz");

        letterCombinations(map, digits, 0, new char[digits.length()], res);

        return res;
    }

    private void letterCombinations(Map<Character,String> map, String digits, int index, char[] chArr, List<String> res){
        if(index>=digits.length()){
            res.add(new String(chArr));
            return;
        }

        char key = digits.charAt(index);
        String str = map.get(key);
        for (int i = 0; i < str.length(); i++) {
            chArr[index] = str.charAt(i);
            letterCombinations(map, digits, index+1, chArr, res);
        }
    }

    /**
     * 51. N 皇后 （关键）
     * @param n
     * @return
     */
    boolean[] row;
    boolean[] col;
    boolean[] leftDiag;
    boolean[] rightDiag;
    public List<List<String>> solveNQueens(int n) {
        row = new boolean[n];
        col = new boolean[n];
        leftDiag = new boolean[2*n-1];
        rightDiag = new boolean[2*n-1];

        String[] board = new String[n];
        for (int i = 0; i < n; i++) {
            StringBuilder sb = new StringBuilder();
            for (int j = 0; j < n; j++) {
                if(i==j){
                    sb.append('Q');
                }else{
                    sb.append('.');
                }
            }
            board[i] = sb.toString();
        }

        List<List<String>> res = new ArrayList<>();
        solveNQueens(res, 0, n, board, new ArrayList<>());

        return res;
    }

    public void solveNQueens(List<List<String>> res, int rowDepth, int n, String[] board, List<String> list){
        if(rowDepth>=n){
            res.add(new ArrayList<>(list));
            return;
        }

        for (int j = 0; j < n; j++) {
            if(!col[j] && !leftDiag[rowDepth-j+n-1] && !rightDiag[rowDepth+j]){
                col[j] = true;
                leftDiag[rowDepth-j+n-1] = true;
                rightDiag[rowDepth+j] = true;

                list.add(board[j]);
                solveNQueens(res, rowDepth+1, n, board, list);

                list.remove(list.size()-1);
                col[j] = false;
                leftDiag[rowDepth-j+n-1] = false;
                rightDiag[rowDepth+j] = false;
            }
        }
    }

    /**
     * 5. 最长回文子串
     * @param s
     * @return
     */
    public String longestPalindrome(String s) {
        if(s==null || s.length()<=1){
            return s;
        }

        int longest = 1;
        String longestStr = s.substring(0,1);
        for (int i = 0; i < s.length() - 1; i++) {
            int one = longestPalindrome(s, i, i);
            int two = longestPalindrome(s,i,i+1);

            int max = Math.max(one ,two);
            if(max>longest){
                if(one>two){
                    int mid = (one-1)/2;
                    longestStr = s.substring(i-mid, i+mid+1);
                }else{
                    int mid = (two-1)/2;
                    longestStr = s.substring(i-mid, i+1+mid+1);
                }
                longest = max;
            }

        }
        return longestStr;
    }

    private int longestPalindrome(String s, int left, int right){
        int longest = 0;
        while(left>=0 && right<s.length()){
            if(s.charAt(left)==s.charAt(right)){
                longest = right-left+1;
                left--;
                right++;
            }else{
                break;
            }
        }
        return longest;
    }

    /**
     * 72. 编辑距离
     * @param word1
     * @param word2
     * @return
     */
    public int minDistance(String word1, String word2) {
        int[][] dp = new int[word1.length()+1][word2.length()+1];
        for (int i = 1; i < word1.length(); i++) {
            dp[0][i] = i;
        }

        for (int j = 1; j < word2.length(); j++) {
            dp[j][0] = j;
        }

        for (int i = 1; i <= word1.length(); i++) {
            for (int j = 1; j <= word2.length(); j++) {
                if(word1.charAt(i-1)==word2.charAt(j-1)){
                    dp[i][j] = dp[i-1][j-1];
                }else{
                    dp[i][j] = Math.min(dp[i-1][j-1], Math.min(dp[i][j-1],dp[i-1][j]))+1;
                }
            }
        }

        return dp[word1.length()][word2.length()];
    }

}
