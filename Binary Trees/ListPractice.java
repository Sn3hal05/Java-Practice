public class ListPractice{
    class TreeNode{
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val){
            this.val=val;
            this.left=null;
            this.right=null;
        }

        
    }
    static class BinaryTree{
            static int idx=-1;

            public static TreeNode buildTree(int arr[]){
                idx++;
                if(arr[idx]==-1) return null;
                
                TreeNode newNode = new TreeNode(arr[idx]);
                newNode.left=buildTree(arr);
                newNode.right=buildTree(arr);
                return newNode;
            }

        }
        public static void main(String[] args){
            int[] arr= {1,2,3,4,-1,-1,5,-1,-1,-1,-1};
            BinaryTree tree = new BinaryTree();
            tree.buildTree(arr);
            
            
        }
}