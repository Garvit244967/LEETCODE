class Solution {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ArrayList<Integer> l1 = new ArrayList<>();
        ListNode temp1 = list1;
        while(temp1 != null){
            l1.add(temp1.val);
            temp1 = temp1.next;
        }
        ListNode temp2 = list2;
        while(temp2 != null){
            l1.add(temp2.val);
            temp2 = temp2.next;
        }
        Collections.sort(l1);
        ListNode dummy = new ListNode(-1);
        ListNode curr = dummy;
        for(int i = 0; i < l1.size(); i++){
            curr.next = new ListNode(l1.get(i));
            curr = curr.next;
        }
        return dummy.next;
    }
}