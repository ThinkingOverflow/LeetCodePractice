package java.org.example;

import java.util.*;

/**
 * 类描述
 *
 * @author ThinkingOverflow
 * @date 2025/3/3
 */
public class Solution {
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

    public boolean canPartition(int[] nums) {
        int sum = 0;
        for (int num : nums) {
            sum += num;
        }

        if(sum%2!=0){
            return false;
        }

        int target = sum/2;
        int n = nums.length;
        int[][] dp = new int[n][target+1];
        for (int[] curNum : dp) {
            Arrays.fill(curNum, -1);
        }
        return dfs(nums, n-1, target, dp);
    }

    private boolean dfs(int[] nums, int i, int curTarget, int[][] dp){
        if(i<0){
            return curTarget==0;
        }

        if(dp[i][curTarget]!=-1){
            return dp[i][curTarget]==1;
        }

        boolean notContainFlag = dfs(nums, i-1, curTarget, dp);
        boolean containFlag = false;
        if(curTarget>=nums[i]){
            containFlag = dfs(nums, i-1, curTarget-nums[i], dp);
        }
        dp[i][curTarget] = notContainFlag||containFlag ? 1 : 0;
        return notContainFlag||containFlag;
    }

    public int numSquares(int n) {
        int[] dp = new int[n+1];

        for (int i = 1; i <= n ; i++) {
            dp[i] = Integer.MAX_VALUE;
            for (int j = 1; j*j <= i ; j++) {
                dp[i] = Math.min(dp[i], dp[i-j*j]+1);
            }
        }
        return dp[n];
    }

    public List<Integer> numSquaresWithComposition(int n){
        int[] numsDp = new int[n+1];
        int[] pathDp = new int[n+1];

        for (int i = 1; i <= n ; i++) {
            numsDp[i] = Integer.MAX_VALUE;
            for (int j = 1; j*j <= i ; j++) {
                int square = j*j;
                if(numsDp[i-square] < Integer.MAX_VALUE && numsDp[i-square]+1 < numsDp[i]){
                    numsDp[i] = numsDp[i-square]+1;
                    pathDp[i] = square;
                }
            }
        }

        List<Integer> returnList = new ArrayList<>();
        int temp = n;
        while(temp>0){
            returnList.add(pathDp[temp]);
            temp -= pathDp[temp];
        }
        return returnList;
    }

    public boolean canPartitionKSubsets(int[] nums, int k) {
        int sum = 0;
        for (int num : nums) {
            sum += num;
        }

        if(sum%k != 0){
            return false;
        }

        int target = sum/k;
        Arrays.sort(nums);
        if(nums[nums.length-1]>target){
            return false;
        }

        return dfs(nums, 0, target, new boolean[nums.length], k, 0);
    }

    private boolean dfs(int[] nums, int startIndex, int target, boolean[] used, int k, int curSum){
        if(k==0){
            return true;
        }

        if(curSum==target){
            return dfs(nums, 0 , target, used, k-1, 0);
        }

        for (int i = startIndex; i < nums.length ; i++) {
            if(used[i]){
                continue;
            }

            if(curSum+nums[i]>target){
                break;
            }

            used[i] = true;
            if(dfs(nums, i+1, target, used, k, curSum+nums[i])){
                return true;
            }
            used[i] = false;
        }
        return false;
    }


    public List<String> letterCombinations(String digits) {
        List<String> res = new ArrayList<>();
        if(digits==null || digits.isEmpty()){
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

        backtrack(res, new StringBuffer(), digits, 0, map);
        return res;
    }

    private void backtrack(List<String> res, StringBuffer sb, String digits, int depth, Map<Character, String> map){
        if(depth==digits.length()){
            res.add(sb.toString());
            return;
        }

        char curNum = digits.charAt(depth);
        String curStr = map.get(curNum);
        for (int i = 0; i < curStr.length(); i++) {
            sb.append(curStr.charAt(i));
            backtrack(res, sb, digits, depth+1, map);
            sb.delete(depth, depth+1);
        }
    }

    public static void main(String[] args) {
        int[] nums = {-1,0,1,2,-1,-4};

    }

    public ListNode sortList(ListNode head) {
        if(head==null || head.next==null){
            return head;
        }

        ListNode dummy = new ListNode(-1);
        dummy.next = head;

        ListNode cur = dummy;
        int length = 0;
        while(cur.next!=null){
            length++;
            cur = cur.next;
        }

        for (int size = 1; size < length ; size = size*2) {
            ListNode pre = dummy;
            ListNode current = dummy.next;

            while(current != null){
                ListNode l1 = current;
                for (int i = 1; i < size && current.next != null; i++) {
                       current = current.next;
                }

                ListNode l2 = current.next;
                current.next = null;
                current = l2;

                if(current==null){
                    pre.next = l1;
                    break;
                }


                for (int i = 1; i < size && current.next != null ; i++) {
                    current = current.next;
                }

                ListNode nextNode = current.next;
                current.next = null;

                ListNode newNode = merge(l1, l2);
                pre.next = newNode;
                while (pre.next!=null){
                    pre = pre.next;
                }

                current = nextNode;
            }


        }
        return dummy.next;

    }



    private ListNode merge(ListNode l1, ListNode l2){
        ListNode dummy = new ListNode(-1);
        ListNode cur = dummy;
        while(l1!=null && l2!=null){
            if(l1.val <= l2.val){
                cur.next = l1;
                l1 = l1.next;
            }else{
                cur.next = l2;
                l2 = l2.next;
            }
            cur = cur.next;
        }

        cur.next = l1!=null ? l1 : l2;
        return dummy.next;
    }

    public boolean searchMatrix(int[][] matrix, int target) {
        int row = matrix.length;
        int col = matrix[0].length;

        int i = col-1;
        int j = 0;
        while (i>=0 && j<row){
            if(target>matrix[i][j]){
                j++;
            }else if(target<matrix[i][j]){
                i--;
            }else{
                return true;
            }
        }
        return false;
    }

    public int minPathSum(int[][] grid) {
        int row = grid.length;
        int col = grid[0].length;

        int[][] dp = new int[row][col];

        dp[0][0] = grid[0][0];
        for (int i = 1; i < col; i++) {
            dp[0][i] = grid[0][i]+dp[0][i-1];
        }

        for (int i = 1; i < row; i++) {
            dp[i][0] = grid[i][0]+dp[i-1][0];
        }


        for (int i = 1; i < row ; i++) {
            for (int j = 1; j < col; j++) {
                dp[i][j] = Math.min(dp[i-1][j], dp[i][j-1])+grid[i][j];
            }
        }

        return dp[row-1][col - 1];
    }

    public void flatten(TreeNode root) {
        while(root!=null){
            if(root.left==null){
                root = root.right;
            }else{
                TreeNode cur = root.left;
                while(cur.right!=null){
                    cur = cur.right;
                }
                cur.right = root.right;
                root.right = root.left;
                root.left = null;
                root = root.right;
            }
        }
    }

    public int orangesRotting(int[][] grid) {
        int row = grid.length;
        int col = grid[0].length;

        Queue<int[]> queue = new LinkedList<>();
        int freshNum = 0;

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                if(grid[i][j] == 2){
                    queue.offer(new int[]{i,j});
                }else if(grid[i][j] == 1){
                    freshNum++;
                }
            }
        }

        int[][] dir = {{0,-1},{-1,0},{0,1},{1,0}};

        int size = queue.size();
        int time = 0;
        while(size!=0 && freshNum>0){
            for (int i = 0; i < size; i++) {
                int[] curIndex = queue.poll();
                for (int[] dirArray : dir) {
                    int newRow = curIndex[0] + dirArray[0];
                    int newCol = curIndex[1] + dirArray[1];
                    if(newRow>=0 && newRow<row && newCol>=0 && newCol<col && grid[newRow][newCol]==1){
                        grid[newRow][newCol] = 2;
                        queue.offer(new int[]{newRow,newCol});
                        freshNum--;
                    }
                }
            }
            size = queue.size();
            time++;
        }

        return freshNum == 0 ? time : -1;
    }

    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> graph = new ArrayList<>();
        int[] inDegree = new int[numCourses];

        for (int i = 0; i < numCourses; i++) {
            graph.add(new ArrayList<>());
        }

        for (int[] pre : prerequisites) {
            int curCourse = pre[0];
            int nextCourse = pre[1];
            graph.get(curCourse).add(nextCourse);
            inDegree[nextCourse]++;
        }

        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < inDegree.length; i++) {
            if(inDegree[i]==0){
                queue.offer(i);
            }
        }

        int count = 0;
        while (queue.size()!=0){
            int curCourse = queue.poll();
            List<Integer> newCourseList = graph.get(curCourse);
            count++;
            for (Integer nextCourse : newCourseList) {
                inDegree[nextCourse]--;
                if(inDegree[nextCourse]==0){
                    queue.offer(nextCourse);
                }
            }
        }
        return count == numCourses;
    }

    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for (int num : nums) {
            if(map.containsKey(num)){
                map.put(num,map.get(num)+1);
            }else{
                map.put(num,1);
            }
        }

        ArrayList[] arr = new ArrayList[nums.length+1];
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            Integer key = entry.getKey();
            int times = entry.getValue();

            if(arr[times]==null){
                ArrayList<Integer> curList = new ArrayList<>();
                curList.add(key);
                arr[times] = curList;
            }else{
                arr[times].add(key);
            }
        }

        int[] res = new int[k];
        int index = 0;

        for (int i = nums.length; i >= 0; i--) {
            if(arr[i]==null){
                continue;
            }

            ArrayList<Integer> curList = arr[i];
            for (int j = 0; j < curList.size() && index<k; j++) {
                res[index++] = curList.get(j);
            }
        }

        return res;
    }

    int ans;
    public int diameterOfBinaryTree(TreeNode root) {
        ans = 0;
        dfs(root);
        return ans-1;
    }

    private int dfs(TreeNode root){
        if(root==null){
            return 0;
        }

        int leftNums = dfs(root.left);
        int rightNums = dfs(root.right);
        ans = Math.max(ans,leftNums+rightNums+1);

        return Math.max(leftNums,rightNums)+1;
    }

    Map<Integer,Integer> balances = new HashMap<>();
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        if(preorder == null || inorder == null){
            return null;
        }

        for (int i = 0; i < inorder.length; i++) {
            balances.put(inorder[i],i);
        }
        return build(preorder, 0, preorder.length-1, inorder, 0, inorder.length-1);
    }

    private TreeNode build(int[] preorder, int preStart, int preEnd, int[] inorder, int inStart, int inEnd){
        if(inStart > inEnd){
            return null;
        }

        TreeNode root = new TreeNode(preorder[preStart]);
        Integer inIndex = balances.get(root.val);

        int preLeftLength = inIndex - inStart;
        root.left = build(preorder, preStart+1, preStart+preLeftLength, inorder, inStart, inIndex-1);
        root.right = build(preorder, preStart+preLeftLength+1, preEnd, inorder, inIndex+1, inEnd);

        return root;
    }

    public int searchInsert(int[] nums, int target) {
        int L = 0;
        int R = nums.length-1;

        while(L<=R){
            int mid = L + (R-L)/2;
            if(nums[mid]==target){
                return mid;
            }else if(nums[mid]<target){
                L = mid+1;
            }else{
                R = mid-1;
            }
        }
        return L;
    }

    public int maxProfit(int[] prices) {
        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;

        for (int i = 0; i < prices.length; i++) {
            if(prices[i]<minPrice){
                minPrice = prices[i];
            }
            maxProfit = Math.max(maxProfit, prices[i]-minPrice);
        }
        return maxProfit;
    }

    public boolean isSymmetric(TreeNode root) {
        if(root==null){
            return true;
        }
        return isMirror(root.left, root.right);
    }

    private boolean isMirror(TreeNode left, TreeNode right){
        if(left==null && right==null){
            return true;
        }

        if(left==null || right==null){
            return false;
        }

        return left.val== right.val
                && isMirror(left.left, right.right)
                && isMirror(left.right, right.left);
    }


    public int majorityElement(int[] nums) {
        int candidate = nums[0];
        int count = 0;

        for (int i = 0; i < nums.length; i++) {
            if(count==0){
                candidate = nums[i];
                count++;
                continue;
            }

            if(nums[i]==candidate){
                count++;
            }else{
                count--;
            }
        }

        int targetNums = 0;
        for (int num : nums) {
            if(num==candidate){
                targetNums++;
            }
        }
        return targetNums > nums.length/2 ? candidate : -1;
    }

    public ListNode mergeKLists(ListNode[] lists) {
        if(lists==null || lists.length==0){
            return null;
        }
        return mergeKListsHelper(lists, 0, lists.length-1);
    }

    private ListNode mergeKListsHelper(ListNode[] lists, int start, int end){
        if(start==end){
            return lists[start];
        }
        if(start<end){
            return null;
        }

        int mid = start+(end-start)/2;
        ListNode left = mergeKListsHelper(lists, start, mid);
        ListNode right = mergeKListsHelper(lists, mid+1, end);
        return mergeTwoLists(left, right);
    }


    private ListNode mergeTwoLists(ListNode l1, ListNode l2){
        ListNode dummy = new ListNode(-1);
        ListNode cur = dummy;

        while(l1!=null && l2!=null){
            if(l1.val<l2.val){
                cur.next = l1;
                l1 = l1.next;
            }else{
                cur.next = l2;
                l2 = l2.next;
            }
            cur = cur.next;
        }

        cur.next = l1==null?l2:l1;
        return dummy.next;
    }

}
