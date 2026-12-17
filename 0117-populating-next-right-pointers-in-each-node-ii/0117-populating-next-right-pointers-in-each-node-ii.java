/*
// Definition for a Node.
class Node {
    public int val;
    public Node left;
    public Node right;
    public Node next;

    public Node() {}
    
    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, Node _left, Node _right, Node _next) {
        val = _val;
        left = _left;
        right = _right;
        next = _next;
    }
};
*/

// class Solution {
//     public Node connect(Node root) {
//         if(root == null){return null;}        
//         Node t = root;
//         populate(t);
//         return root;
//     }
//     private void populate(Node t){
//         Node sec = t;
//         while(t.left != null){
//             sec = t.left;
//             while(t!=null){
//                 if(t.left != null){t.left.next = t.right;}
//                 if(t.next != null){
//                     if(t.next.left != null){
//                         t.right.next = t.next.left;
//                     }                   
//                     else{
//                         t.right.next = t.next.right;
//                     }
//                 }
//                  t = t.next;
//             }
//             t = sec;
//         }
//     }
// }
// above solution only works for perfect BT
class Solution {
    public Node connect(Node root) {

        Node curr = root;

        while (curr != null) {

            Node dummy = new Node(0);
            Node tail = dummy;

            while (curr != null) {

                if (curr.left != null) {
                    tail.next = curr.left;
                    tail = tail.next;
                }

                if (curr.right != null) {
                    tail.next = curr.right;
                    tail = tail.next;
                }

                curr = curr.next;
            }

            curr = dummy.next;
        }

        return root;
    }
}