class Solution {
    public ListNode reverseList(ListNode head) {
        ArrayList<Integer> l1 = new ArrayList<>();
        ListNode temp = head;
        while(temp != null){
            l1.add(temp.val);
            temp = temp.next;
        }
        Collections.reverse(l1);
        ListNode dummy = new ListNode(-1);
        ListNode curr = dummy;

        for(int i = 0; i < l1.size(); i++) {
            curr.next = new ListNode(l1.get(i));
            curr = curr.next;
        }

        return dummy.next;
    }
}