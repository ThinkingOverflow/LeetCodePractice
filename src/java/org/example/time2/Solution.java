package java.org.example.time2;

import java.util.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * 类描述
 *
 * @author ThinkingOverflow
 * @date 2025/10/12
 */
public class Solution {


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

    public class ListNode {
        int val;
        ListNode next;
        ListNode(int x) {
            val = x;
            next = null;
        }
    }

    /**
     * 两数之和
     * @param nums
     * @param target
     * @return
     */
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer> save = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if(save.containsKey(target-nums[i])){
                return new int[]{save.get(target-nums[i]),i};
            }
            save.put(nums[i],i);
        }
        return new int[0];
    }

    /**
     * 字母异位词分组 解法1
     * @param strs
     * @return
     */
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> save = new HashMap<>();
        for (int i = 0; i < strs.length; i++) {
            char[] curArr = strs[i].toCharArray();
            Arrays.sort(curArr);
            String curKey = new String(curArr);
            save.putIfAbsent(curKey, new ArrayList<>());
            save.get(curKey).add(strs[i]);
        }
        return new ArrayList<>(save.values());
    }

    /**
     *  解法2
     * 时间复杂度更加优
     */
    public List<List<String>> groupAnagrams1(String[] strs) {
        Map<String, List<String>> save = new HashMap<>();
        for (int i = 0; i < strs.length; i++) {
            char[] curArr = strs[i].toCharArray();
            int[] count = new int[26];
            for (int j = 0; j < curArr.length; j++) {
                count[curArr[j]-'a']++;
            }

            StringBuffer sb = new StringBuffer();
            for (int j = 0; j < 26; j++) {
                if(count[j]!=0){
                    sb.append((char)('a'+j));
                    sb.append(count[j]);
                }
            }
            String key = sb.toString();

            save.putIfAbsent(key, new ArrayList<>());
            save.get(key).add(strs[i]);
        }
        return new ArrayList<>(save.values());
    }

    /**
     * 最长连续序列
     * @param nums
     * @return
     */
    public int longestConsecutive(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }

        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }

        int maxLength = 0;
        for (int num : set) {
            if(!set.contains(num-1)){
                int next = num+1;
                while(set.contains(next)){
                    next++;
                }
                maxLength = Math.max(next-num,maxLength);
            }
        }
        return maxLength;
    }


    /**
     * 移动零
     * @param nums
     */
    public void moveZeroes(int[] nums) {
        if(nums==null || nums.length==0){
            return;
        }
        int j = 0;
        for (int i = 0; i < nums.length; i++) {
            if(nums[i]!=0){
                swap(nums,i,j++);
            }
        }
    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    /**
     * 无重复字符的最长子串
     * @param s
     * @return
     */
    public int lengthOfLongestSubstring(String s) {
        if(s==null || s.length()==0){
            return 0;
        }
        Map<Character, Integer> map = new HashMap<>();

        int left = 0;
        int maxLength = 0;
        for (int right = 0; right < s.length(); right++) {
            char curCh = s.charAt(right);
            if(map.containsKey(curCh) && map.get(curCh)>=left){
                left = map.get(curCh)+1;
            }
            map.put(curCh, right);
            maxLength = Math.max(maxLength, right-left+1);
        }
        return maxLength;
    }

    /**
     * 盛最多水的容器
     * @param height
     * @return
     */
    public int maxArea(int[] height) {
        if(height==null || height.length==0){
            return 0;
        }

        int left = 0;
        int right = height.length-1;
        int maxArea = 0;
        while(left<right){
            maxArea = Math.max(Math.min(height[left],height[right])*(right-left),maxArea);
            if(height[left]<height[right]){
                left++;
            }else{
                right--;
            }
        }
        return maxArea;
    }

    /**
     * 和为 k 的子数组
     */
    public int subarraySum(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        int count = 0;
        int subArrSum = 0;
        map.put(0, 1);
        for (int i = 0; i < nums.length; i++) {
            subArrSum += nums[i];
            if(map.containsKey(subArrSum-k)){
                count += map.get(subArrSum-k);
            }
            map.put(subArrSum, map.getOrDefault(subArrSum, 0)+1);
        }
        return count;
    }

    /**
     * 最大子数组和
     */
    public int maxSubArray(int[] nums) {
        int[] dp = new int[nums.length+1];
        int max = Integer.MIN_VALUE;
        for (int i = 1; i <= nums.length; i++) {
            if(dp[i-1]>0){
                dp[i] = dp[i-1]+nums[i-1];
            }else{
                dp[i] = nums[i-1];
            }
            max = Math.max(max,dp[i]);
        }
        return max;
    }

    /**
     * 合并区间
     * @param intervals
     * @return
     */
    public int[][] merge(int[][] intervals) {
        if(intervals==null || intervals.length==0){
            return new int[0][2];
        }

        Arrays.sort(intervals, (a,b)->{
            return a[0]-b[0];
        });

        List<int[]> merge = new ArrayList<>();
        for (int[] interval : intervals) {
            if(merge.size()==0 || merge.get(merge.size()-1)[1]< interval[0]){
                merge.add(interval);
            }else{
                merge.get(merge.size()-1)[1] = Math.max(merge.get(merge.size()-1)[1], interval[1]);
            }
        }
        return merge.toArray(new int[merge.size()][]);
    }

    /**
     * 轮转数组
     * @param nums
     * @param k
     */
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        k %= n;
        reverse(nums, 0, n - 1);
        reverse(nums, 0, k - 1);
        reverse(nums, k, n - 1);
    }

    private void reverse(int[] nums, int start, int end){
        while (start < end){
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }

    }


    /**
     * 除自身以外数组的乘积
     */
    public int[] productExceptSelf(int[] nums) {
        int[] result = new int[nums.length];
        result[0] = 1;
        for (int i = 1; i < nums.length ; i++) {
            result[i] = result[i-1] * nums[i-1];
        }

        int rightMul = 1;
        for (int i = nums.length-1; i >= 0; i--) {
            result[i] = result[i] * rightMul;
            rightMul *= nums[i];
        }

        return result;
    }

    /**
     * 三数之和
     * @param nums
     * @return
     */
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        if(nums.length < 3){
            return res;
        }

        Arrays.sort(nums);
        for (int i = 0; i < nums.length - 2; i++) {
            if(i>0 && nums[i]==nums[i-1]){
                continue;
            }

            int target = -nums[i];
            int left = i+1;
            int right = nums.length-1;

            while (left < right){
                int curSum = nums[left]+nums[right];
                if(curSum==target){
                    res.add(Arrays.asList(nums[i], nums[left], nums[right]));

                    do{
                        left++;
                    }while(left<right && nums[left]==nums[left-1]);

                    do{
                        right--;
                    }while (left<right && nums[right]==nums[right+1]);

                }else if(curSum>target){
                    right--;
                }else{
                    left++;
                }
            }
        }
        return res;
    }

    /**
     * 接雨水
     * @param height
     * @return
     */
    public int trap(int[] height) {
        if(height==null || height.length<3){
            return 0;
        }

        int left = 0;
        int right = height.length-1;
        int leftMax= 0;
        int rightMax = 0;
        int water = 0;

        while(left<right){
            if(height[left]<height[right]){
                if(height[left]>=leftMax) {
                    leftMax = height[left];
                }else{
                    water += leftMax-height[left];
                }
                left++;
            }else{
                if(height[right]>=rightMax) {
                    rightMax = height[right];
                }else{
                    water += rightMax-height[right];
                }
                right--;
            }
        }

        return water;
    }

    /**
     * 缺失的第一个正数
     * @param nums
     * @return
     */
    public int firstMissingPositive(int[] nums) {
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            while(nums[i]>0 && nums[i]<=n && nums[nums[i]-1]!=nums[i]){
                swap(nums, i, nums[i]-1);
            }
        }

        for (int i = 0; i < n; i++) {
            if(nums[i]!=i+1){
                return i+1;
            }
        }
        return n+1;
    }

    /**
     * 相交链表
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

        while(mA!=mB){
            mA = mA==null?headB:mA.next;
            mB = mB==null?headA:mB.next;
        }
        return mA;
    }

    /**
     * 搜索二维矩阵
     * @param matrix
     * @param target
     * @return
     */
    public boolean searchMatrix(int[][] matrix, int target) {
        int row = 0;
        int col = matrix[0].length-1;

        while(row<matrix.length && col>=0){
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
     * 找到字符串中所有字母异位词
     */
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> res = new ArrayList<>();
        if(s.length() < p.length()){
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

        for (int i = 0; i < s.length()-p.length(); i++) {
            sArr[s.charAt(i)-'a']--;
            sArr[s.charAt(i+p.length())-'a']++;
            if(Arrays.equals(sArr, pArr)){
                res.add(i+1);
            }
        }
        return res;
    }


    /**
     * 滑动窗口最大值
     * @param nums
     * @param k
     * @return
     */
    public int[] maxSlidingWindow(int[] nums, int k) {
        if(nums==null || nums.length<k){
            return new int[0];
        }

        Deque<Integer> queue = new ArrayDeque<>();
        int[] res = new int[nums.length-k+1];
        int count = 0;
        for (int i = 0; i < nums.length ; i++) {
            while(!queue.isEmpty() && nums[i]>nums[queue.getLast()]){
                queue.removeLast();
            }
            //添加新元素
            queue.addLast(i);
            //移除头部越界约束
            if(i-k>=0 && queue.getFirst()==i-k){
                queue.removeFirst();
            }
            //最后再添加当前区间最大元素到数组
            if(i>=k-1){
                res[count++] = nums[queue.getFirst()];
            }
        }
        return res;

    }

    /**
     * 矩阵置零
     * @param matrix
     */
    public void setZeroes(int[][] matrix) {
        if(matrix==null || matrix.length==0 || matrix[0].length==0){
            return;
        }
        int n = matrix.length;
        int m = matrix[0].length;
        boolean firstRowZeroFlag = false;
        boolean firstColZeroFlag = false;

        for (int i = 0; i < n ; i++) {
            if(matrix[i][0]==0){
                firstColZeroFlag = true;
                break;
            }
        }

        for (int i = 0; i < m ; i++) {
            if(matrix[0][i]==0){
                firstRowZeroFlag = true;
                break;
            }
        }

        for (int i = 1; i < n; i++) {
            for (int j = 1; j < m; j++) {
                if(matrix[i][j]==0){
                    matrix[i][0] = 0;
                    matrix[0][j] = 0;
                }
            }
        }

        for (int i = n-1; i >= 1 ; i--) {
            for (int j = m-1; j >= 1 ; j--) {
                if(matrix[i][0] == 0 || matrix[0][j] == 0){
                    matrix[i][j] = 0;
                }
            }
        }

        if(firstRowZeroFlag){
            for (int i = 0; i < m; i++) {
                matrix[0][i] = 0;
            }
        }

        if(firstColZeroFlag){
            for (int i = 0; i < n; i++) {
                matrix[i][0] = 0;
            }
        }
    }

    /**
     * 螺旋矩阵
     * @param matrix
     * @return
     */
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> res = new ArrayList<>();
        if(matrix==null || matrix.length==0 || matrix[0].length==0){
            return res;
        }

        int left = 0;
        int right = matrix[0].length-1;
        int top = 0;
        int bottom = matrix.length-1;

        while(left<=right && top<=bottom){
            for (int i = left; i <= right; i++) {
                res.add(matrix[top][i]);
            }
            top++;

            for (int i = top; i <=  bottom ; i++) {
                res.add(matrix[i][right]);
            }
            right--;

            if(top<=bottom){
                for (int i = right; i >= left ; i--) {
                    res.add(matrix[bottom][i]);
                }
                bottom--;
            }

            if(left<=right){
                for (int i = bottom; i >= top ; i--) {
                    res.add(matrix[i][left]);
                }
                left++;
            }
        }
        return res;

    }

    /**
     * 141. 环形链表
     */
    public boolean hasCycle(ListNode head) {
        if(head==null){
            return false;
        }

        ListNode slow = head;
        ListNode fast = head;
        while(fast.next!=null && fast.next.next!=null){
            slow = slow.next;
            fast = fast.next.next;
            if(slow==fast){
                return true;
            }
        }
        return false;
    }

    /**
     * 142. 环形链表 II
     */
    public ListNode detectCycle(ListNode head) {
        if(head==null){
            return null;
        }

        ListNode slow = head;
        ListNode fast = head;
        while(fast.next!=null && fast.next.next!=null){
            slow = slow.next;
            fast = fast.next.next;
            if(slow==fast){
                ListNode p1 = head;
                while (p1!=slow){
                    p1 = p1.next;
                    slow = slow.next;
                }
                return p1;
            }
        }
        return null;
    }

    /**
     * 48 旋转图像
     * @param matrix
     */
    public void rotate(int[][] matrix) {
        if(matrix==null || matrix.length==0 || matrix[0].length==0){
            return;
        }

        int n = matrix.length;
        for (int i = 0; i < n / 2; i++) {
            for (int j = 0; j < (n+1)/2; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[n-j-1][i];
                matrix[n-j-1][i] = matrix[n-i-1][n-j-1];
                matrix[n-i-1][n-j-1] = matrix[j][n-i-1];
                matrix[j][n-i-1] = temp;
            }
        }
    }

    /**
     * 206. 反转链表
     */
    public ListNode reverseList(ListNode head) {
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


    /**
     * 234. 回文链表
     */
    public boolean isPalindrome(ListNode head) {
        if(head==null || head.next==null){
            return true;
        }

        ListNode s = head;
        ListNode f = head;

        while(f.next!=null && f.next.next!=null){
            s = s.next;
            f = f.next.next;
        }

        ListNode secondHalfHead = s.next;
        s.next = null;
        ListNode newHead = reverseList(secondHalfHead);

        ListNode p1 = head;
        ListNode p2 = newHead;

        while(p1!=null && p2!=null){
            if(p1.val != p2.val){
                return false;
            }
            p1 = p1.next;
            p2 = p2.next;
        }
        return true;
    }

    /**
     * 21. 合并两个有序链表
     */
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummy= new ListNode(-1);
        ListNode mov = dummy;

        while(list1!=null && list2!=null){
            if(list1.val>list2.val){
                mov.next = list2;
                list2 = list2.next;
            }else{
                mov.next = list1;
                list1 = list1.next;
            }
            mov = mov.next;
        }

        mov.next = list1==null?list2:list1;
        return dummy.next;
    }

    /**
     * 2. 两数相加
     */
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        int carry = 0;
        ListNode dummy = new ListNode(-1);
        ListNode mov = dummy;
        while(l1!=null || l2!=null){
            int num1 = l1==null?0:l1.val;
            int num2 = l2==null?0:l2.val;

            int sum = num1+num2+carry;
            carry = sum/10;
            mov.next = new ListNode(sum%10);
            mov = mov.next;

            l1= l1==null?null:l1.next;
            l2= l2==null?null:l2.next;
        }

        if(carry!=0){
            mov.next = new ListNode(carry);
        }

        return dummy.next;
    }

    /**
     * 19. 删除链表的倒数第 N 个结点
     */
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(-1);
        dummy.next = head;
        ListNode fast = dummy;
        ListNode slow = dummy;

        while(n>0){
            fast = fast.next;
            n--;
        }

        while(fast.next!=null){
            fast = fast.next;
            slow = slow.next;
        }

        ListNode tempNode = slow.next;
        slow.next = tempNode.next;
        tempNode.next = null;

        return dummy.next;
    }

    /**
     * 24. 两两交换链表中的节点
     **/
    public ListNode swapPairs(ListNode head) {
        ListNode dummy = new ListNode(-1);
        dummy.next = head;
        ListNode mov = dummy;
        while(mov.next!=null && mov.next.next!=null){
            ListNode saveNode = mov.next.next.next;
            ListNode temp = mov.next;
            mov.next = temp.next;
            mov.next.next = temp;
            temp.next = saveNode;
            mov = mov.next.next;
        }
        return dummy.next;
    }

    /**
     * 138. 随机链表的复制
     */
    public Node copyRandomList(Node head) {
        if(head==null){
            return null;
        }

        Node mv = head;
        while(mv!=null){
            Node next = mv.next;
            Node temp = new Node(mv.val);
            mv.next = temp;
            temp.next = next;
            mv = mv.next.next;
        }

        mv = head;
        while(mv!=null){
            mv.next.random = mv.random==null?null:mv.random.next;
            mv = mv.next.next;
        }

        Node newHead = head.next;
        mv = head;
        while(mv!=null){
            Node temp = mv.next;
            mv.next = temp.next;
            temp.next = temp.next==null?null:temp.next.next;
            mv = mv.next;
        }

        return newHead;
    }

    /**
     * 199. 二叉树的右视图
     */
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        rightSideViewHelper(root, res, 0);
        return res;
    }

    private void rightSideViewHelper(TreeNode root, List<Integer> res, int depth){
        if(root==null){
            return;
        }
        if(depth==res.size()){
            res.add(root.val);
        }

        if(root.right!=null){
            rightSideViewHelper(root.right, res, depth+1);
        }

        if(root.left!=null){
            rightSideViewHelper(root.left, res, depth+1);
        }
    }

    /**
     * 236. 二叉树的最近公共祖先
     */
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if(root==null || root==p || root==q){
            return root;
        }

        TreeNode left = lowestCommonAncestor(root.left, p, q);
        TreeNode right = lowestCommonAncestor(root.right, p, q);

        if(left!=null && right!=null){
            return root;
        }

        if(left!=null){
            return left;
        }

        if(right!=null){
            return right;
        }

        return null;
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
                    bfs(grid, i, j);
                    count++;
                }
            }
        }
        return count;
    }

    private void bfs(char[][] grid, int i, int j){
        if(i<0 || i>=grid.length || j<0 || j>=grid[0].length || grid[i][j]=='0'){
            return;
        }

        grid[i][j]='0';
        bfs(grid, i-1, j);
        bfs(grid, i+1, j);
        bfs(grid, i, j-1);
        bfs(grid, i, j+1);
    }

    /**
     * 994. 腐烂的橘子
     */
    public int orangesRotting(int[][] grid) {
        if(grid==null || grid.length==0 || grid[0]==null || grid[0].length==0){
            return -1;
        }

        int fresh = 0;
        Deque<int[]> queue = new ArrayDeque<>();
        int n = grid.length;
        int m = grid[0].length;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if(grid[i][j]==1){
                    fresh++;
                }else if(grid[i][j]==2){
                    queue.addLast(new int[]{i,j,0});
                }
            }
        }

        int maxTime = 0;
        int[][] direction = {{0,1},{0,-1},{1,0},{-1,0}};
        while(!queue.isEmpty()){
            int[] temp = queue.removeFirst();
            int i = temp[0];
            int j = temp[1];
            int time = temp[2];
            maxTime = Math.max(maxTime, time);

            for (int[] dir : direction) {
                int newRow = i+dir[0];
                int newCol = j+dir[1];
                if(newRow>=0 && newRow<n && newCol>=0 && newCol<m && grid[newRow][newCol]==1){
                    grid[newRow][newCol] = 2;
                    queue.addLast(new int[]{newRow,newCol,time+1});
                    fresh--;
                }
            }
        }
        if(fresh!=0){
            return -1;
        }
        return maxTime;
    }

    /**
     * 437. 路径总和 III
     * */
    int pathSumCount = 0;
    public int pathSum(TreeNode root, int targetSum) {
        Map<Long, Integer> map = new HashMap<>();
        map.put(0L, 1);
        pathSumHelper(root, targetSum, map, 0L);
        return pathSumCount;
    }

    private void pathSumHelper(TreeNode root, int targetSum, Map<Long, Integer> map, long sum){
        if(root==null){
            return;
        }

        sum += root.val;
        long keyVal = sum - targetSum;
        if(map.containsKey(keyVal)){
            pathSumCount += map.get(keyVal);
        }
        map.put(sum, map.getOrDefault(sum, 0)+1);

        pathSumHelper(root.left, targetSum, map, sum);
        pathSumHelper(root.right, targetSum, map, sum);

        map.put(sum, map.get(sum)-1);
    }


    /**
     * 78. 子集
     */
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        backtrackSubsets(res, new ArrayList<>(), nums, 0);
        return res;
    }

    private void backtrackSubsets(List<List<Integer>> res, List<Integer> tempList, int[] nums, int start){
        res.add(new ArrayList<>(tempList));

        for (int i = start; i < nums.length; i++) {
            tempList.add(nums[i]);
            backtrackSubsets(res, tempList, nums, i+1);
            tempList.remove(tempList.size()-1);
        }
    }

    /**
     * 74. 搜索二维矩阵
     */
    public boolean searchMatrix1(int[][] matrix, int target) {
        if(matrix==null || matrix.length==0 || matrix[0]==null || matrix[0].length==0){
            return false;
        }

        int m = matrix.length;
        int n = matrix[0].length;
        int start = 0;
        int end = m*n-1;

        while(start<=end){
            int mid = end-(end-start)/2;
            int i = mid/n;
            int j = mid%n;
            if(matrix[i][j]==target){
                return true;
            }else if(matrix[i][j]>target){
                end = mid-1;
            }else{
                start = mid+1;
            }
        }
        return false;
    }

    /**
     * 34. 在排序数组中查找元素的第一个和最后一个位置
     */
    public int[] searchRange(int[] nums, int target) {
        if(nums==null || nums.length==0){
            return new int[]{-1,-1};
        }
        int l = searchLeftSide(nums, 0 , nums.length-1, target);
        int r = searchRightSide(nums, 0 , nums.length-1, target);
        return new int[]{l,r};
    }

    private int searchLeftSide(int[] nums, int l, int r,int target){
        int result = -1;
        while(l<=r){
            int mid = l+(r-l)/2;
            if(nums[mid]==target){
                result = mid;
                r = mid-1;
            } else if(nums[mid]<target){
                l = mid+1;
            }else{
                r = mid-1;
            }
        }
        return result;
    }

    private int searchRightSide(int[] nums, int l, int r,int target){
        int result = -1;
        while(l<=r){
            int mid = l+(r-l)/2;
            if(nums[mid]==target){
                result = mid;
                l = mid+1;
            } else if(nums[mid]>target){
                r = mid-1;
            }else{
                l = mid+1;
            }
        }
        return result;
    }


    /**
     * 22. 括号生成
     */
    public List<String> generateParenthesis(int n) {
        List<List<String>> dp = new ArrayList<>();

        dp.add(new ArrayList<>());
        dp.get(0).add("");

        for (int i = 1; i <= n ; i++) {
            dp.add(new ArrayList<>());
            for (int j = 0; j < i; j++) {
                List<String> leftDp = dp.get(j);
                List<String> rightDp = dp.get(i-1-j);

                for (String left : leftDp) {
                    for (String right : rightDp) {
                        dp.get(i).add("("+left+")"+right);
                    }
                }
            }
        }
        return dp.get(n);
    }

    /**
     * 543. 二叉树的直径
     */
    int maxDiameter = 0;
    public int diameterOfBinaryTree(TreeNode root) {
        diameterOfBinaryTreeHelper(root);
        return maxDiameter;
    }

    private int diameterOfBinaryTreeHelper(TreeNode root){
        if(root==null){
            return 0;
        }

        int leftDiameter = diameterOfBinaryTreeHelper(root.left);
        int rightDiameter = diameterOfBinaryTreeHelper(root.right);

        maxDiameter = Math.max(maxDiameter, leftDiameter+rightDiameter);
        return Math.max(leftDiameter, rightDiameter)+1;
    }

    /**
     * 207. 课程表
     */
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) {
            graph.add(new ArrayList<>());
        }

        int[] inDegree = new int[numCourses];
        for (int[] arr : prerequisites) {
            int curCourse = arr[1];
            int nextCourse = arr[0];
            graph.get(curCourse).add(nextCourse);
            inDegree[nextCourse]++;
        }

        Deque<Integer> queue = new LinkedList<>();
        for (int i = 0; i < inDegree.length; i++) {
            if(inDegree[i]==0){
                queue.addLast(i);
            }
        }

        int count = 0;
        while(!queue.isEmpty()){
            int zeroDegreeCourse = queue.removeFirst();
            count++;
            List<Integer> nextCourses = graph.get(zeroDegreeCourse);
            for (Integer nextCourse : nextCourses) {
                inDegree[nextCourse]--;
                if(inDegree[nextCourse]==0){
                    queue.addLast(nextCourse);
                }
            }
        }
        return count==numCourses;
    }


    /**
     * 131. 分割回文串
     */
    public List<List<String>> partition(String s) {
        List<List<String>> res = new ArrayList<>();
        if(s==null || s.length()==0){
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

        for (int i = 2; i < n ; i++) {
            for (int j = 0; j < n-i; j++) {
                if(s.charAt(j)==s.charAt(j+i) && dp[j+1][j+i-1]){
                    dp[j][j+i] = true;
                }
            }
        }
        partitionDfs(dp, res, new ArrayList<>(), 0, s);
        return res;
    }

    private void partitionDfs(boolean[][] dp, List<List<String>> res, List<String> curPath, int start, String s){
        int n = s.length();
        if(start == n){
            res.add(new ArrayList<>(curPath));
        }

        for (int end = start; end < n; end++) {
            if(dp[start][end]){
                curPath.add(s.substring(start, end+1));
                partitionDfs(dp, res, curPath, end+1, s);
                curPath.remove(curPath.size()-1);
            }
        }
    }

    /**
     * 226. 翻转二叉树
     */
    public TreeNode invertTree(TreeNode root) {
        if(root==null){
            return null;
        }

        TreeNode newRight = invertTree(root.left);
        TreeNode newLeft = invertTree(root.right);
        root.left = newLeft;
        root.right = newRight;
        return root;
    }

    /**
     * 739. 每日温度
     */
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int[] answer = new int[n];

        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = n-1; i >=0 ; i--) {
            int curTemp = temperatures[i];
            while(!stack.isEmpty() && curTemp>=temperatures[stack.peek()]){
                stack.pop();
            }

            if(stack.isEmpty()){
                answer[i] = 0;
            }else{
                answer[i] = stack.peek()-i;
            }
            stack.push(i);
        }
        return answer;
    }

    /**
     * 20. 有效的括号
     */
    public boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        char[] ch = s.toCharArray();
        for (int i = 0; i < s.length(); i++) {
            char c = ch[i];
            if(c=='(' || c=='[' || c=='{'){
                stack.push(c);
            }else{
                if(stack.isEmpty()){
                    return false;
                }
                char popCh = stack.pop();
                if(c==')' && popCh!='('){
                    return false;
                }
                if(c==']' && popCh!='['){
                    return false;
                }
                if(c=='}' && popCh!='{'){
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }

    /**
     * 394. 字符串解码
     */
    public String decodeString(String s) {
        Deque<String> strStack = new ArrayDeque<>();
        Deque<Integer> numStack = new ArrayDeque<>();

        int k = 0;
        StringBuilder curStr = new StringBuilder();
        for (char c : s.toCharArray()) {
            if(Character.isDigit(c)){
                k = k*10 + (c-'0');
            }else if(c=='['){
                strStack.push(curStr.toString());
                numStack.push(k);
                k = 0;
                curStr = new StringBuilder();
            }else if(c==']'){
                String preStr = strStack.pop();
                curStr = new StringBuilder(preStr + curStr.toString().repeat(numStack.pop()));
            }else{
                curStr.append(c);
            }
        }
        return curStr.toString();
    }

    /**
     * 55. 跳跃游戏
     */
    public boolean canJump(int[] nums) {
        int maxDistance = 0;
        int step = 0;
        while(step<=maxDistance && step<nums.length-1){
            maxDistance = Math.max(maxDistance, step+nums[step]);
            step++;
        }

        if(step>=nums.length-1){
            return maxDistance>=nums.length-1;
        }
        return false;
    }

    /**
     * 45. 跳跃游戏 II
     * */
    public int jump(int[] nums) {
        int jumpNum = 0;
        int maxDistance = 0;
        int index = 0;
        while(maxDistance<nums.length-1){
            int tempDistance= maxDistance;
            while(index<=tempDistance){
                maxDistance = Math.max(maxDistance, index+nums[index]);
                index++;
            }
            jumpNum++;
        }
        return jumpNum;
    }

    /**
     * 63. 不同路径
     */
    public int uniquePaths(int m, int n) {
        int[][] dp = new int[m][n];
        for (int i = 1; i < m; i++) {
            dp[i][0] = 1;
        }

        for (int i = 1; i < n; i++) {
            dp[0][i] = 1;
        }

        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n ; j++) {
                dp[i][j] = dp[i-1][j] + dp[i][j-1];
            }
        }
        return dp[m-1][n-1];
    }

    /**
     * 63. 不同路径 II
     */
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        if(obstacleGrid==null || obstacleGrid.length==0){
            return 0;
        }

        if(obstacleGrid.length==1 && obstacleGrid[0].length==1){
            return obstacleGrid[0][0]==1?0:1;
        }


        int m = obstacleGrid.length;
        int n = obstacleGrid[0].length;

        int[][] dp = new int[m][n];
        for (int i = 1; i < m; i++) {
            if(obstacleGrid[i-1][0] == 0){
                dp[i][0] = 1;
            }else{
                break;
            }
        }

        for (int i = 1; i < n; i++) {
            if(obstacleGrid[0][i-1] == 0){
                dp[0][i] = 1;
            }else{
                break;
            }
        }

        for (int i = 1; i < m ; i++) {
            for (int j = 1; j < n ; j++) {
                int temp = 0;
                temp = obstacleGrid[i-1][j] == 0? dp[i-1][j]+temp : temp;
                temp = obstacleGrid[i][j-1] == 0? dp[i][j-1]+temp : temp;
                dp[i][j] = temp;
            }
        }
        return obstacleGrid[m-1][n-1]==1?0:dp[m-1][n-1];
    }

    /**
     * 64. 最小路径和
     */
    public int minPathSum(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] dp = new int[m][n];

        dp[0][0] = grid[0][0];
        for (int i = 1; i < m ; i++) {
            dp[i][0] = dp[i-1][0] + grid[i][0];
        }
        for (int i = 1; i < n ; i++) {
            dp[0][i] = dp[0][i-1] + grid[0][i];
        }

        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                dp[i][j] = Math.min(dp[i-1][j], dp[i][j-1]) + grid[i][j];
            }
        }
        return dp[m-1][n-1];
    }

    /**
     * 139. 单词拆分
     */
    public boolean wordBreak(String s, List<String> wordDict) {
        if(s==null || s.length()==0 || wordDict==null || wordDict.size()==0){
            return false;
        }

        int n = s.length();
        boolean[] dp = new boolean[n+1];
        dp[0] = true;

        HashSet<String> curSet = new HashSet<>(wordDict);
        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < i; j++) {
                if(dp[j] && curSet.contains(s.substring(j,i))){
                    dp[i] = true;
                    break;
                }
            }
        }

        return dp[n];
    }

    /**
     * 198. 打家劫舍
     */
    public int rob(int[] nums) {
        if(nums==null || nums.length==0){
            return 0;
        }

        if(nums.length==1){
            return nums[0];
        }

        int[] dp = new int[nums.length+1];
        dp[1] = nums[0];
        for (int i = 2; i <= nums.length; i++) {
            dp[i] = Math.max(dp[i-1], dp[i-2]+nums[i-1]);
        }
        return dp[nums.length];
    }

    /**
     * 148. 排序链表
     */
    public ListNode sortList(ListNode head) {
        if(head==null || head.next==null){
            return head;
        }

        ListNode slow = head;
        ListNode fast = head;
        while(fast.next!=null && fast.next.next!=null){
            slow = slow.next;
            fast = fast.next.next;
        }

        ListNode nextHead = slow.next;
        slow.next = null;
        ListNode left = sortList(head);
        ListNode right = sortList(nextHead);
        return merge(left, right);
    }

    private ListNode merge(ListNode left, ListNode right){
        ListNode dummy = new ListNode(-1);
        ListNode mov = dummy;
        while(left!=null && right!=null){
            if(left.val < right.val){
                mov.next = left;
                left = left.next;
            }else{
                mov.next = right;
                right = right.next;
            }
            mov = mov.next;
        }

        mov.next = left==null? right:left;
        return dummy.next;
    }

    /**
     * 287. 寻找重复数
     */
    public int findDuplicate(int[] nums) {
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            while(i!=nums[i]-1){
                if(nums[nums[i]-1]==nums[i]){
                    return nums[i];
                }
                swap(nums, i, nums[i]-1);
            }

        }
        return -1;
    }

    /**
     * 309. 买卖股票的最佳时机
     */
    public int maxProfit(int[] prices) {
        if(prices==null || prices.length<=1){
            return 0;
        }

        int buyPrice = prices[0];
        int maxProfit = 0;
        for (int i = 1; i < prices.length ; i++) {
            if(prices[i]>buyPrice){
                maxProfit = Math.max(maxProfit, prices[i]-buyPrice);
            }else if(prices[i]<buyPrice){
                buyPrice = prices[i];
            }
        }

        return maxProfit;
    }

    /**
     * 5. 最长回文子串
     */
    public String longestPalindrome(String s) {
        if(s==null || s.length()<=1){
            return s;
        }
        int start = 0;
        int maxLen = 0;

        for (int i = 0; i < s.length()-1; i++) {
            int len1 = getMaxDiameter(s, i, i);
            int len2 = getMaxDiameter(s, i, i+1);

            int len = Math.max(len1, len2);
            if(len>maxLen){
                start = i - (len-1)/2;
                maxLen = len;
            }
        }
        return s.substring(start, start+maxLen);
    }

    private int getMaxDiameter(String s, int l, int r){
        while(l>=0 && r<s.length() && s.charAt(l)==s.charAt(r)){
            l--;
            r++;
        }
        return r-l-1;
    }

    /**
     * 70. 爬楼梯
     */
    public int climbStairs(int n) {
        if(n<=2){
            return n;
        }

        int[] dp = new int[n+1];
        dp[1] = 1;
        dp[2] = 2;

        for (int i = 3; i <= n ; i++) {
            dp[i] = dp[i-1]+dp[i-2];
        }
        return dp[n];
    }

    /**
     * 114. 二叉树展开为链表 前序遍历做法
     */
    public void flatten(TreeNode root) {
        if(root==null){
            return;
        }

        while(root!=null){
            if(root.left==null){
                root = root.right;
            }else{
                TreeNode mov = root.left;
                while(mov.right!=null){
                    mov = mov.right;
                }
                mov.right = root.right;
                root.right = root.left;
                root.left = null;
                root = root.right;
            }
        }
    }

    /**
     * 114. 二叉树展开为链表 后序遍历做法
     */
    TreeNode pre = null;
    public void flatten1(TreeNode root) {
        if(root==null){
            return;
        }

        flatten1(root.right);
        flatten1(root.left);
        root.right = pre;
        root.left = null;
        pre = root;
    }

    public int minDistance(String word1, String word2) {
        int m = word1.length();
        int n = word2.length();

        int[][] dp = new int[m+1][n+1];
        for (int i = 1; i <= m ; i++) {
            dp[i][0] = i;
        }

        for (int j = 1; j <= n ; j++) {
            dp[0][j] = j;
        }

        for (int i = 1; i <= m ; i++) {
            for (int j = 1; j <= n ; j++) {
                if(word1.charAt(i-1)==word2.charAt(j-1)){
                    dp[i][j] = dp[i-1][j-1];
                }else{
                    dp[i][j] = Math.min(dp[i-1][j-1], Math.min(dp[i-1][j],dp[i][j-1]))+1;
                }
            }
        }
        return dp[m][n];

    }

    /**
     * 75. 颜色分类
     */
    public void sortColors(int[] nums) {
        if(nums==null || nums.length<2){
            return;
        }

        int low = 0;
        int mid = 0;
        int high = nums.length-1;
        while(mid<=high){
            if(nums[mid]==0){
                swap(nums, low, mid);
                low++;
                mid++;
            }else if(nums[mid]==1){
                mid++;
            }else{
                swap(nums, mid, high);
                high--;
            }
        }
    }

    /**
     * 763. 划分字母区间
     */
    public List<Integer> partitionLabels(String s) {
        List<Integer> res = new ArrayList<>();
        if(s==null || s.length()==0){
            return res;
        }

        int[] lastPlace = new int[26];
        for (int i = 0; i < s.length(); i++) {
            lastPlace[s.charAt(i)-'a'] = i;
        }

        int start = 0, end = 0;
        for (int i = 0; i < s.length(); i++) {
            end = Math.max(end, lastPlace[s.charAt(i)-'a']);
            if(end==i){
                res.add(end-start+1);
                start = i+1;
                end = i+1;
            }
        }
        return res;
    }

    /**
     * 152. 乘积最大子数组
     * @param nums
     * @return
     */
    public int maxProduct(int[] nums) {
        if(nums==null || nums.length==0){
            return 0;
        }

        int curMax = nums[0];
        int curMin = nums[0];
        int max = nums[0];

        for (int i = 1; i < nums.length; i++) {
            int tempMax = curMax;
            curMax = Math.max(nums[i], Math.max(tempMax*nums[i], curMin*nums[i]));
            curMin = Math.min(nums[i], Math.min(tempMax*nums[i], curMin*nums[i]));
            max = Math.max(max,curMax);
        }
        return max;
    }

    /**
     * 17. 电话号码的字母组合
     */
    public List<String> letterCombinations(String digits) {
        List<String> res = new ArrayList<>();
        if(digits==null || digits.length()==0){
            return res;
        }

        Map<Character, String> map = new HashMap<>();
        map.put('2', "abc");
        map.put('3', "def");
        map.put('4', "ghi");
        map.put('5', "jkl");
        map.put('6', "mno");
        map.put('7', "pqrs");
        map.put('8', "tuv");
        map.put('9', "wxyz");

        backtrack(digits, 0, res, new StringBuilder(), map);
        return res;
    }

    private void backtrack(String digits, int depth,  List<String> res,  StringBuilder sb, Map<Character, String> map){
        if(depth==digits.length()){
            res.add(sb.toString());
            return;
        }

        char ch = digits.charAt(depth++);
        String str = map.get(ch);
        for (int i = 0; i < str.length(); i++) {
            sb.append(str.charAt(i));
            backtrack(digits, depth, res, sb, map);
            sb.delete(sb.length()-1, sb.length());
        }
    }

    /**
     * 124. 二叉树中的最大路径和
     */
    int maxNum = Integer.MIN_VALUE;
    public int maxPathSum(TreeNode root) {
        maxPathSumHelper(root);
        return maxNum;
    }

    private int maxPathSumHelper(TreeNode root){
        if(root==null){
            return 0;
        }

        int leftMax = maxPathSumHelper(root.left);
        int rightMax = maxPathSumHelper(root.right);

        int tempMax1 = rightMax>0? rightMax+root.val : root.val;
        int tempMax2 = leftMax>0? leftMax+tempMax1 : tempMax1;
        maxNum = Math.max(maxNum, tempMax2);
        return Math.max(0, Math.max(leftMax, rightMax))+root.val;
    }

    /**
     * 79. 单词搜索
     */
    public boolean exist(char[][] board, String word) {
        if(board==null || board.length==0 || board[0]==null || board[0].length==0){
            return false;
        }
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if(existHelper(board, new boolean[board.length][board[0].length], word, 0, i, j)){
                    return true;
                }
            }
        }
        return false;
    }

    private boolean existHelper(char[][] board, boolean[][] path, String word, int depth, int i, int j){
        char curCh = word.charAt(depth);
        if(curCh != board[i][j]){
            return false;
        }
        depth = depth+1;
        path[i][j] = true;
        if(depth==word.length()){
            return true;
        }

        int[][] directions = {{0,1},{0,-1},{1,0},{-1,0}};
        for (int[] direction : directions) {
            int curI = i+direction[0];
            int curJ = j+direction[1];
            if(curI>=0 && curI<board.length && curJ>=0 && curJ<board[0].length && !path[curI][curJ]){
                if(existHelper(board, path, word, depth, curI, curJ)){
                    return true;
                }
            }
        }
        path[i][j] = false;
        return false;
    }

    /**
     * 300. 最长递增子序列
     */
    public int lengthOfLIS(int[] nums) {
        if(nums==null || nums.length==0){
            return 0;
        }

        int[] dp = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            dp[i] = 1;
        }

        int curLongest = 1;
        for (int i = 1; i < nums.length ; i++) {
            for (int j = 0; j < i; j++) {
                if(nums[i]>nums[j]){
                    dp[i] = Math.max(dp[i], dp[j]+1);
                }
            }
            curLongest = Math.max(curLongest, dp[i]);
        }

        return curLongest;
    }


    /**
     * 35. 搜索插入位置
     */
    public int searchInsert(int[] nums, int target) {
        if(nums==null || nums.length==0){
            return 0;
        }

        int high = nums.length-1;
        int low = 0;

        while (low<=high){
            int mid = low + (high-low)/2;
            if(nums[mid]==target){
                return mid;
            }else if(nums[mid]>target){
                high = mid-1;
            }else{
                low = mid+1;
            }
        }
        return low;
    }

    /**
     * 46. 全排列
     */
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        if(nums==null || nums.length==0){
            return res;
        }
        permuteBacktrack(res, new ArrayList<>(), nums, new boolean[nums.length]);
        return res;
    }

    private void permuteBacktrack(List<List<Integer>> res, List<Integer> tempList, int[] nums, boolean[] used){
        if(tempList.size()==nums.length){
            res.add(new ArrayList<>(tempList));
            return;
        }

        for (int i = 0; i < nums.length; i++) {
            if(used[i]){
                continue;
            }
            tempList.add(nums[i]);
            used[i] = true;
            permuteBacktrack(res, tempList, nums, used);
            tempList.remove(tempList.size()-1);
            used[i] = false;
        }
    }

    /**
     * 102. 二叉树的层序遍历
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
            List<Integer> tempList = new ArrayList<>();
            while(size>0){
                TreeNode curNode = queue.removeFirst();
                tempList.add(curNode.val);
                if(curNode.left!=null){
                    queue.addLast(curNode.left);
                }
                if(curNode.right!=null){
                    queue.addLast(curNode.right);
                }
                size--;
            }
            res.add(tempList);
        }
        return res;
    }

    /**
     * 31. 下一个排列
     * @param nums
     */

    public void nextPermutation(int[] nums){
        if(nums==null || nums.length<=1){
            return;
        }

        for (int i = nums.length-2; i>=0; i--) {
            if(nums[i]<nums[i+1]){
                for (int j = nums.length-1; j >= i+1 ; j--) {
                    if(nums[j]>nums[i]){
                        swap(nums,i,j);
                        reverse(nums,i+1,nums.length-1);
                        return;
                    }
                }
            }
        }
        reverse(nums,0,nums.length-1);
    }

    /**
     * 1143. 最长公共子序列
     */
    public int longestCommonSubsequence1(String text1, String text2) {
        if(text1==null || text1.isEmpty() || text2==null || text2.isEmpty()){
            return 0;
        }

        int m = text1.length();
        int n = text2.length();

        int[][] dp = new int[m+1][n+1];
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n ; j++) {
                if(text1.charAt(i-1) == text2.charAt(j-1)){
                    dp[i][j] = dp[i-1][j-1]+1;
                }else{
                    dp[i][j] = Math.max(dp[i-1][j],dp[i][j-1]);
                }
            }
        }
        return dp[m][n];
    }

    /**
     * 1143. 最长公共子序列 （优化空间）
     */
    public int longestCommonSubsequence(String text1, String text2) {
        if(text1==null || text1.isEmpty() || text2==null || text2.isEmpty()){
            return 0;
        }

        int m = text1.length();
        int n = text2.length();

        int[] dp = new int[n+1];
        for (int i = 1; i <= m; i++) {
            int pre = 0;
            for (int j = 1; j <= n ; j++) {
                int temp = dp[j];
                if(text1.charAt(i-1) == text2.charAt(j-1)){
                    dp[j] = pre+1;
                }else{
                    dp[j] = Math.max(dp[j],dp[j-1]);
                }
                pre = temp;
            }
        }
        return dp[n];
    }

    /**
     * 108. 将有序数组转换为二叉搜索树
     */
    public TreeNode sortedArrayToBST(int[] nums) {
        if(nums==null || nums.length==0){
            return null;
        }
        return sortedArrayToBSTHelper(nums, 0, nums.length-1);
    }

    private TreeNode sortedArrayToBSTHelper(int[] nums, int low, int high){
        if(low>high){
            return null;
        }

        if(low==high){
            return new TreeNode(nums[low]);
        }

        int mid = low + (high-low)/2;
        TreeNode root = new TreeNode(nums[mid]);
        TreeNode left = sortedArrayToBSTHelper(nums, low, mid-1);
        TreeNode right = sortedArrayToBSTHelper(nums, mid+1, high);
        root.left = left;
        root.right = right;
        return root;
    }

    /**
     * 98. 验证二叉搜索树
     **/
    public boolean isValidBST(TreeNode root) {
        return isValidBST(root, Long.MAX_VALUE, Long.MIN_VALUE);
    }

    private boolean isValidBST(TreeNode root, long upper, long lower){
        if(root==null){
            return true;
        }

        if(root.val<=lower || root.val>=upper){
            return false;
        }

        return isValidBST(root.left, root.val, lower) && isValidBST(root.right, upper, root.val);
    }

    /**
     * 51. N皇后
     */
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> res = new ArrayList<>();
        if(n<=0){
            return res;
        }

        boolean[] cols = new boolean[n];
        boolean[] mainDiag = new boolean[2*n-1];
        boolean[] subDiag = new boolean[2*n-1];
        String[] board = new String[n];

        for (int i = 0; i < n; i++) {
            StringBuilder row = new StringBuilder();
            for (int j = 0; j < n; j++) {
                if (j == i) {
                    row.append('Q');
                } else {
                    row.append('.');
                }
            }
            board[i] = row.toString();
        }

        solveNQueensHelper(res, new ArrayList<>(), n, 0, mainDiag, subDiag, cols, board);
        return res;
    }

    private void solveNQueensHelper(List<List<String>> res, List<String> tempList, int n, int depth,
                                    boolean[] mainDiag, boolean[] subDiag, boolean[] cols, String[] board){
        if(depth==n){
            res.add(new ArrayList<>(tempList));
            return;
        }

        for (int i = 0; i < n; i++) {
            if(!cols[i] && !mainDiag[i-depth+n-1] && !subDiag[depth+i]){
                tempList.add(board[i]);
                cols[i] = true;
                mainDiag[i-depth+n-1] = true;
                subDiag[depth+i] = true;

                solveNQueensHelper(res, tempList, n, depth+1, mainDiag, subDiag, cols, board);

                tempList.remove(tempList.size()-1);
                cols[i] = false;
                mainDiag[i-depth+n-1] = false;
                subDiag[depth+i] = false;
            }
        }
    }

    /**
     * 完全平方数
     */
    public int numSquares(int n) {
        int[] dp = new int[n+1];

        for (int i = 1; i <= n; i++) {
            dp[i] = Integer.MAX_VALUE;
            for (int j = 1; j*j <= i ; j++) {
                dp[i] = Math.min(dp[i], dp[i-j*j]+1);
            }
        }

        return dp[n];
    }

    /**
     * 组合总和
     */
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        if(candidates==null || candidates.length==0){
            return res;
        }
        combinationSumHelper(res, new ArrayList<>(), candidates, target, 0);
        return res;
    }

    private void combinationSumHelper(List<List<Integer>> res, List<Integer> temp, int[] candidates, int target, int start){
        if(target<0){
            return;
        }

        if(target==0){
            res.add(new ArrayList<>(temp));
            return;
        }

        for (int i = start; i < candidates.length; i++) {
            temp.add(candidates[i]);
            combinationSumHelper(res, temp, candidates, target-candidates[i],  i);
            temp.remove(temp.size()-1);
        }
    }


    /**
     * 153. 寻找旋转排序数组中的最小值
     */
    public int findMin(int[] nums) {
        if(nums.length==1){
            return nums[0];
        }

        int left = 0;
        int right = nums.length-1;
        while(left<right){
            int mid = left + (right-left)/2;

            if(nums[mid]>nums[right]){
                left = mid +1;
            }else{
                right = mid;
            }

        }
        return nums[left];
    }

    /**
     * 416. 分割等和子集
     */
    public boolean canPartition(int[] nums) {
        if(nums==null || nums.length==0){
            return false;
        }

        int sum = 0;
        for (int num : nums) {
            sum += num;
        }

        if(sum%2!=0){
            return false;
        }

        int target = sum/2;
        boolean[] dp = new boolean[target+1];
        dp[0] = true;

        for (int num : nums) {
            for (int i = target; i >=num; i--) {
                dp[i] = dp[i] || dp[i-num];
                if(i==target && dp[i]){
                    return true;
                }
            }
        }
        return dp[target];
    }

    /**
     * 322. 零钱兑换
     */
    public int coinChange(int[] coins, int amount) {
        if(coins==null || coins.length==0){
            return -1;
        }

        int[] dp = new int[amount+1];
        Arrays.fill(dp,amount+1);
        dp[0] = 0;
        for (int coin : coins) {
            for (int i = coin; i <= amount; i++) {
                dp[i] = Math.min(dp[i], dp[i-coin]+1);
            }
        }
        return dp[amount]==amount+1?-1:dp[amount];
    }

    /**
     * 494. 目标和
     */
    public int findTargetSumWays(int[] nums, int target) {
        if(nums==null || nums.length==0){
            return 0;
        }

        int sum = 0;
        for (int num : nums) {
            sum += num;
        }

        int baseNum = (sum+target)/2;
        if(sum<target || (sum+target)%2!=0){
            return 0;
        }

        int[] dp = new int[baseNum+1];
        dp[0] = 1;
        for (int num : nums) {
            for (int i = baseNum; i >= num ; i--) {
                dp[i] = dp[i]+dp[i-num];
            }
        }
        return dp[baseNum];
    }

    /**
     * 101. 对称二叉树
     */
    public boolean isSymmetric(TreeNode root) {
        if(root==null){
            return true;
        }
        return isSymmetricHelper(root.left, root.right);
    }

    private boolean isSymmetricHelper(TreeNode left, TreeNode right){
        if(left==null && right==null){
            return true;
        }
        if(left==null || right==null || left.val!=right.val){
            return false;
        }

        return isSymmetricHelper(left.left, right.right) && isSymmetricHelper(left.right, right.left);
    }

    /**
     * 23. 合并K个升序链表：最小堆做法，时间复杂度 O(NlogK)，空间复杂度 O(K)
     */
    public ListNode mergeKLists1(ListNode[] lists) {
        if(lists==null || lists.length==0){
            return null;
        }

        PriorityQueue<ListNode> minStack = new PriorityQueue<>((a,b) -> a.val-b.val);
        for (ListNode curNode : lists) {
            if(curNode!=null){
                minStack.offer(curNode);
            }
        }

        ListNode dummy = new ListNode(-1);
        ListNode mov = dummy;
        while(!minStack.isEmpty()){
            ListNode cur = minStack.poll();
            mov.next = cur;
            mov = mov.next;
            if(cur.next!=null){
                minStack.add(cur.next);
            }
        }
        return dummy.next;
    }

    /**
     * 23. 合并K个升序链表：分治做法，时间复杂度 O(NlogK)，空间复杂度 O(log k)
     */
    public ListNode mergeKLists(ListNode[] lists){
        if(lists==null || lists.length==0){
            return null;
        }
        return mergeKListsHelper(lists, 0, lists.length-1);
    }

    private ListNode mergeKListsHelper(ListNode[] lists, int start, int end){
        if(start>end){
            return null;
        }

        if(start==end){
            return lists[start];
        }

        int mid = start + (end-start)/2;
        ListNode left = mergeKListsHelper(lists, start, mid);
        ListNode right = mergeKListsHelper(lists, mid+1, end);
        return mergeKListsHelperMerge(left, right);
    }

    private ListNode mergeKListsHelperMerge(ListNode left, ListNode right){
        if(left==null || right==null){
            return left==null?right:left;
        }

        ListNode dummy = new ListNode(-1);
        ListNode mov = dummy;
        while(left!=null && right!=null){
            if(left.val<right.val){
                mov.next = left;
                left = left.next;
            }else{
                mov.next = right;
                right = right.next;
            }
            mov = mov.next;
        }
        mov.next = left==null?right:left;
        return dummy.next;
    }

    /**
     * 215. 数组中的第K个最大元素 （使用迭代法可解出最后一个用例）
     */
    Random random = new Random();
    public int findKthLargest(int[] nums, int k) {
        return findKthLargestHelper(nums, nums.length-k, 0, nums.length-1);
    }

    private int findKthLargestHelper(int[] nums, int targetPlace, int left, int right){
        int pivot = findKthLargestQuickSort(nums, left, right);
        if(pivot==targetPlace){
            return nums[pivot];
        }else if(pivot>targetPlace){
            return findKthLargestHelper(nums, targetPlace, left, pivot-1);
        }else{
            return findKthLargestHelper(nums, targetPlace, pivot+1, right);
        }
    }

    private int findKthLargestQuickSort(int[] nums, int left, int right){
        int randomIndex = left + random.nextInt(right-left+1);
        swap(nums, right, randomIndex);

        int i = left-1;
        for (int j = left; j < right ; j++) {
            if(nums[j]<nums[right]){
                i++;
                swap(nums, i, j);
            }
        }
        swap(nums, i+1, right);
        return i+1;
    }

    /**
     * 104. 二叉树的最大深度
     */
    public int maxDepth(TreeNode root) {
        if(root==null){
            return 0;
        }

        int leftDepth = maxDepth(root.left);
        int rightDepth = maxDepth(root.right);
        return Math.max(leftDepth, rightDepth)+1;
    }

    /**
     * 33. 搜索旋转排序数组
     * 找到有序的部分，根据有序的不部分进行判断二分查找
     */
    public int search(int[] nums, int target) {
        if(nums==null || nums.length==0){
            return -1;
        }

        int left = 0;
        int right = nums.length-1;

        while(left<=right){
            int mid = left + (right-left)/2;

            if(nums[mid]==target){
                return mid;
            }

            if(nums[mid]>=nums[left]){// 左边有序，右边可能有序可能无序（不影响）
                if(nums[mid]>target && target>=nums[left]){//如果 target 在左边有序的区间内（这个容易判断优先判断）
                    right = mid-1;
                }else{
                    left = mid+1;
                }
            }else{// 右边有序，左边可能有序可能无序（不影响）
                if(target>nums[mid] && target<=nums[right]){//同样先判断有序的部分
                    left = mid+1;
                }else{
                    right = mid-1;
                }
            }
        }
        return -1;
    }


    /**
     * 347. 前 K 个高频元素
     * 大顶堆实现，时间复杂度 O(NlogK)，空间复杂度 O(N)
     * 还有桶排序实现，时间复杂度 O(N)，空间复杂度 O(N)
     */
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> save = new HashMap<>();
        for (int num : nums) {
            save.put(num, save.getOrDefault(num, 0) + 1);
        }

        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a,b)->b[1]-a[1]);
        for (Integer key : save.keySet()) {
            int value = save.get(key);
            maxHeap.offer(new int[]{key, value});
        }

        int[] result = new int[k];
        for (int i = 0; i < k; i++) {
            int[] curArr = maxHeap.poll();
            result[i] = curArr[0];
        }
        return result;
    }


    /**
     * 230. 二叉搜索树中第 K 小的元素
     */
    public int kthSmallest(TreeNode root, int k) {
        if(root==null){
            return -1;
        }
        Deque<TreeNode> kStack = new ArrayDeque<>();
        while(!kStack.isEmpty() || root!=null){
            while(root!=null){
                kStack.push(root);
                root = root.left;
            }
            TreeNode curNode = kStack.pop();
            k--;
            if(k==0){
                return curNode.val;
            }
            root = curNode.right;
        }
        return -1;
    }


    /**
     * 84. 柱状图中最大的矩形
     * 单调栈
     */
    public int largestRectangleArea(int[] heights) {
        if(heights==null || heights.length==0){
            return 0;
        }

        int n = heights.length;
        int[] newHeight = new int[n+2];
        for (int i = 0; i < heights.length ; i++) {
            newHeight[i+1] = heights[i];
        }

        Deque<Integer> stack = new ArrayDeque<>();
        int maxArea = 0;
        for (int i = 0; i < newHeight.length; i++) {
            while(!stack.isEmpty() && newHeight[stack.peek()]>newHeight[i]){
                int curH = stack.pop();
                int left = stack.peek();//没有哨兵这里要判断 stack是否为null，为null这里设置-1
                int right = i;
                int width = right-left-1;
                maxArea = Math.max(maxArea, newHeight[curH]*width);
            }
            stack.push(i);
        }
        //没有左右哨兵，最后stack里面还有元素要继续判断
        return maxArea;
    }

    /**
     * 105. 从前序与中序遍历序列构造二叉树
     */
    int preIndex = 0;
    Map<Integer, Integer> buildTreeMap = new HashMap<>();
    public TreeNode buildTree(int[] preorder, int[] inorder) {

        for (int i = 0; i < inorder.length; i++) {
            buildTreeMap.put(inorder[i], i);
        }
        return buildTreeHelper( preorder, inorder, 0, inorder.length-1);
    }

    private TreeNode buildTreeHelper(int[] preorder, int[] inorder, int inL, int inR){
        if(inR<inL){
            return null;
        }
        if(inL==inR){
            preIndex++;
            return new TreeNode(inorder[inL]);
        }

        int midIndex = buildTreeMap.get(preorder[preIndex++]);
        TreeNode curNode = new TreeNode(inorder[midIndex]);
        curNode.left = buildTreeHelper(preorder, inorder, inL, midIndex-1);
        curNode.right = buildTreeHelper(preorder, inorder, midIndex+1, inR);
        return curNode;
    }


    /**
     * 169. 多数元素
     * 投票算法
     */
    public int majorityElement(int[] nums) {
        int count = 0;
        int compareNum = -1;
        for (int i = 0; i < nums.length; i++) {
            if(count==0){
                compareNum = nums[i];
                count++;
            }else{
                if(compareNum==nums[i]){
                    count++;
                }else{
                    count--;
                }
            }
        }
        return compareNum;
    }

    /**
     * 118. 杨辉三角
     */
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> res = new ArrayList<>();
        if(numRows==0){
            return res;
        }
        for (int i = 0; i < numRows; i++) {
            if(i==0){
                res.add(new ArrayList<>(List.of(1)));
                continue;
            }
            if(i==1){
                res.add(new ArrayList<>(List.of(1,1)));
                continue;
            }
            List<Integer> lastList = res.get(i - 1);
            List<Integer> curList = new ArrayList<>();
            curList.add(1);
            for (int j = 1; j < i; j++) {
                curList.add(lastList.get(j-1)+lastList.get(j));
            }
            curList.add(1);
            res.add(curList);
        }
        return res;
    }


    public ListNode reverseKGroup(ListNode head, int k) {
        if(head==null || head.next==null){
            return head;
        }

        ListNode dummy = new ListNode(-1);
        dummy.next = head;
        ListNode pre = dummy;
        ListNode end = dummy;
        while(end.next!=null){
            for (int i = 0; i < k && end!=null; i++) {
                end = end.next;
            }
            if(end==null){
                break;
            }

            ListNode start = pre.next;
            ListNode nextStart = end.next;
            end.next = null;
            ListNode newStart = reverse(start);

            pre.next = newStart;
            start.next = nextStart;

            pre = start;
            end = pre;
        }
        return dummy.next;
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

    /**
     * 76. 最小覆盖子串
     */
    public String minWindow(String s, String t) {
        if(s==null || t==null || s.length()==0 || t.length()==0 || s.length()<t.length()){
            return "";
        }

        int[] need = new int[128];
        for (char c : t.toCharArray()) {
            need[c]++;
        }

        int minCoverSubStringLen = Integer.MAX_VALUE;
        int left = 0;
        int right = 0;
        int count = 0;
        int start = 0;

        char[] sArr = s.toCharArray();
        while(right<s.length()){
            char ch = sArr[right];
            if(need[ch]>0){
                count++;
            }
            need[ch]--;
            while(count==t.length()){
                if(minCoverSubStringLen>right-left+1){
                    minCoverSubStringLen = right-left+1;
                    start = left;
                }

                char removeCh = sArr[left];
                need[removeCh]++;
                left++;
                if(need[removeCh]>0){
                    count--;
                }
            }
            right++;
        }
        return minCoverSubStringLen==Integer.MAX_VALUE ? "" : s.substring(start, start+minCoverSubStringLen);
    }

    /**
     * 94. 二叉树的中序遍历
     */
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        inorderTraversalHelper(root, res);
        return res;
    }

    private void inorderTraversalHelper(TreeNode root, List<Integer> res){
        if(root==null){
            return;
        }

        inorderTraversalHelper(root.left, res);
        res.add(root.val);
        inorderTraversalHelper(root.right, res);
    }

    /**
     * 4. 寻找两个正序数组的中位数
     */
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int m = nums1.length;
        int n = nums2.length;
        if(m>n){
            return findMedianSortedArrays(nums2, nums1);
        }

        int left = 0;
        int right = m;
        while(left<=right){
            int i = (left+right)/2;
            int j = (m+n+1)/2-i;

            int topLeft1 = i==0?Integer.MIN_VALUE:nums1[i-1];
            int bottomRight1 = i==m?Integer.MAX_VALUE:nums1[i];
            int topLeft2 = j==0?Integer.MIN_VALUE:nums2[j-1];
            int bottomRight2 = j==n?Integer.MAX_VALUE:nums2[j];

            if(topLeft1<=bottomRight2 && topLeft2<=bottomRight1){
                if((m+n)%2==1){
                    //左半部分的元素个数一定大于等于右半部分
                    return Math.max(topLeft1, topLeft2);
                }else{
                    return (Math.max(topLeft1, topLeft2)+Math.min(bottomRight1, bottomRight2))/2.0;
                }
            }else if(topLeft1>bottomRight2){
                right = i-1;
            }else{
                left = i+1;
            }

        }
        return 0.0;
    }

    /**
     * 32. 最长有效括号
     */
    public int longestValidParentheses(String s) {
        if(s==null || s.length()==0){
            return 0;
        }

        int maxLength = 0;
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(-1);
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if(ch == '('){
                stack.push(i);
            }else{
                stack.pop();
                if(stack.isEmpty()){
                    stack.push(i);
                }else{
                    maxLength = Math.max(maxLength, i-stack.peek());
                }
            }
        }
        return maxLength;
    }

    public static void main(String[] args) {
        ExecutorService executorService = Executors.newFixedThreadPool(10);
    }

}
