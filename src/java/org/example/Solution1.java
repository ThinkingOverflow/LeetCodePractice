package java.org.example;

import java.util.*;

/**
 * 类描述
 *
 * @author ThinkingOverflow
 * @date 2025/8/21
 */
public class Solution1 {

    public class ListNode {
        int val;
        Solution.ListNode next;
        ListNode(int x) {
            val = x;
            next = null;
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
        for (int num : nums){
            sum += num;
        }

        if(sum%2!=0){
            return false;
        }

        int target = sum/2;
        int[][] dp = new int[nums.length][target+1];
        for (int[] arrs : dp) {
            Arrays.fill(arrs, -1);
        }
        return dfs(nums, nums.length-1, target, dp);
    }

    private boolean dfs(int[] nums, int i, int target, int[][] dp){
        if(i<0){
            return target == 0;
        }

        if(dp[i][target] != -1){
            return dp[i][target] == 1;
        }

        boolean notContainFlag = dfs(nums, i-1, target, dp);
        boolean containFlag = false;
        if(nums[i] <= target){
            containFlag = dfs(nums, i-1, target-nums[i], dp);
        }
        dp[i][target] = notContainFlag||containFlag ? 1 : 0;
        return notContainFlag||containFlag;
    }


    public void rotate(int[][] matrix) {
        int n = matrix.length;

        for (int i = 0; i < n / 2; i++) {
            int upRow = i;
            int downRow = n - 1 - i;

            for (int j = 0; j < n; j++) {
                int temp = matrix[upRow][j];
                matrix[upRow][j] = matrix[downRow][j];
                matrix[downRow][j] = temp;
            }
        }

        for (int i = 0; i < n-1; i++) {
            for (int j = i+1; j < n ; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
    }

    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        dfs(res, new ArrayList<>(), target, 0, candidates);
        return res;
    }

    private void dfs(List<List<Integer>> res, List<Integer> curList, int curTarget, int index, int[] candidates){
        if(index == candidates.length){
            return;
        }

        if(curTarget==0){
            res.add(new ArrayList<>(curList));
            return;
        }

        dfs(res,curList,curTarget,index+1,candidates);

        if(curTarget-candidates[index]>=0){
            curList.add(candidates[index]);
            dfs(res,curList,curTarget-candidates[index],index,candidates);
            curList.remove(curList.size()-1);
        }
    }

    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res= new ArrayList<>();
        ArrayList<Integer> curList = new ArrayList<>(nums.length);
        for (int num : nums) {
            curList.add(num);
        }
        dfs(res, 0, nums, curList);
        return res;
    }

    private void dfs(List<List<Integer>> res, int curIndex, int[] nums, List<Integer> curList){
        if(curIndex == nums.length){
            res.add(new ArrayList<>(curList));
            return;
        }

        for (int i = curIndex; i < nums.length ; i++) {
            Collections.swap(curList, curIndex, i);
            dfs(res, curIndex+1, nums, curList);
            Collections.swap(curList, curIndex, i);
        }
    }



    private void swap(int[] arr, int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    private final Random RANDOM = new Random(System.currentTimeMillis());

    public int findKthLargest(int[] nums, int k) {
        int n = nums.length;
        int left = 0;
        int right = n - 1;
        int target = n - k;
        while (true) {
            int j = partition(nums, left, right);
            if (j == target) {
                return nums[j];
            } else if (j < target) {
                left = j + 1;
            } else {
                right = j - 1;
            }
        }
    }

    private int partition(int[] nums, int left, int right){
        int randomIndex = left + RANDOM.nextInt(right - left + 1);
        swap(nums, left, randomIndex);

        int pivot = nums[left];
        int le = left + 1;
        int ge = right;
        while (true) {
            while (le <= ge && nums[le] < pivot) {
                le++;
            }
            while (le <= ge && nums[ge] > pivot) {
                ge--;
            }
            if (le >= ge) {
                break;
            }
            swap(nums, le, ge);
            le++;
            ge--;
        }
        swap(nums, left, ge);
        return ge;
    }

    public List<String> generateParenthesis(int n) {
        List<List<String>> dp = new ArrayList<>();
        ArrayList<String> zeroList = new ArrayList<>();
        zeroList.add("");
        dp.add(0, zeroList);

        for (int i = 1; i <= n ; i++) {
            ArrayList<String> curList = new ArrayList<>();

            for (int j = 0; j < i; j++) {
                List<String> p = dp.get(j);
                List<String> q = dp.get(i-j-1);
                for (String pStr : p) {
                    for (String qStr : q) {
                        curList.add("("+pStr+")"+qStr);
                    }
                }
            }
            dp.add(i, curList);
        }
        return dp.get(n);
    }

    TreeNode pre = null;
    public void flatten(TreeNode root){
        if(root==null){
            return;
        }

        flatten(root.right);
        flatten(root.left);
        root.right = pre;
        root.left = null;
        pre = root;
    }

    public Node copyRandomList(Node head) {
        if(head==null){
            return head;
        }

        Node cur = head;
        while (cur != null) {
            Node temp = new Node(cur.val);
            temp.next = cur.next;
            cur.next = temp;
            cur = temp.next;
        }

        cur = head;
        while(cur != null){
            if(cur.random != null){
                cur.next.random = cur.random.next;
            }
            cur = cur.next.next;
        }

        cur = head.next;
        Node returnNode = head.next;
        Node pre = head;
        while(cur.next != null){
            pre.next = cur.next;
            cur.next = cur.next.next;
            pre = pre.next;
            cur = cur.next;
        }
        pre.next = null;
        return returnNode;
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

        PriorityQueue<Integer> pq = new PriorityQueue<>(new Comparator<Integer>() {
            @Override
            public int compare(Integer key1, Integer key2) {
                return map.get(key1) - map.get(key2);
            }
        });
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            Integer key = entry.getKey();
            int times = entry.getValue();
            if(pq.size()<k){
                pq.add(key);
            }else{
                if(times>map.get(pq.peek())){
                    pq.remove();
                    pq.add(key);
                }
            }
        }

        int[] res = new int[k];
        int i = 0;
        while (!pq.isEmpty()){
            res[i++] = pq.remove();
        }

        return res;
    }


    public int subarraySum(int[] nums, int k) {
        Map<Integer,Integer> map = new HashMap<>();
        int sum = 0;
        map.put(0,1);
        int count = 0;

        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            int preSum = sum - k;
            if(map.containsKey(preSum)){
                count += map.get(preSum);
            }
            map.put(sum, map.getOrDefault(sum,0)+1);
        }
        return count;
    }

    int totalPathSum = 0;
    public int pathSum(TreeNode root, int targetSum) {
        if(root==null){
            return 0;
        }
        Map<Long, Integer> curMap = new HashMap<>();
        curMap.put(0L,1);
        dfs(root, targetSum, 0L, curMap);
        return totalPathSum;
    }

    private void dfs(TreeNode curRoot, int targetSum, Long curSum, Map<Long, Integer> curMap){
        if(curRoot==null){
            return;
        }

        curSum = curSum + curRoot.val;
        Long preSum = curSum - targetSum;
        if(curMap.containsKey(preSum)){
            totalPathSum += curMap.get(preSum);
        }
        curMap.put(curSum, curMap.getOrDefault(curSum,0)+1);
        dfs(curRoot.left, targetSum, curSum, curMap);
        dfs(curRoot.right, targetSum, curSum, curMap);
        curMap.put(curSum, curMap.get(curSum)-1);
    }

}
