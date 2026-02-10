package java.org.example.time2;

/**
 * 类描述
 *
 * @author ThinkingOverflow
 * @date 2025/12/18
 */
public class Trie {

    private class ChildNode{
        ChildNode[] children;
        boolean isEnd;

        ChildNode(){
            children = new ChildNode[26];
            isEnd = false;
        }
    }

    private ChildNode root;

    public Trie() {
        root = new ChildNode();
    }

    public void insert(String word) {
        if(word.isEmpty()){
            return;
        }

        ChildNode curNode = root;
        for (char ch : word.toCharArray()) {
            int index = ch-'a';
            if(curNode.children[index]==null){
                curNode.children[index] = new ChildNode();
            }
            curNode = curNode.children[index];
        }
        curNode.isEnd = true;
    }

    public boolean search(String word) {
        if(word.isEmpty()){
            return true;
        }

        ChildNode curNode = root;
        for (char ch : word.toCharArray()) {
            int index = ch-'a';
            if(curNode.children[index]==null){
                return false;
            }
            curNode = curNode.children[index];
        }
        return curNode.isEnd;
    }

    public boolean startsWith(String prefix) {
        if(prefix.isEmpty()){
            return true;
        }
        ChildNode curNode = root;
        for (char ch : prefix.toCharArray()) {
            int index = ch-'a';
            if(curNode.children[index]==null){
                return false;
            }
            curNode = curNode.children[index];
        }
        return true;
    }

    /**
     * 136. 只出现一次的数字
     * @param nums
     * @return
     */
    public int singleNumber(int[] nums) {
        int res = 0;
        for (int num : nums) {
            res ^= num;
        }
        return res;
    }
}
