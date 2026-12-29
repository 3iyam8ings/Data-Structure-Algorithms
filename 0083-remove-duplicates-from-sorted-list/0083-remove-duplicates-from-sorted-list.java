class Solution {
    public ListNode deleteDuplicates(ListNode head) {

        if(head == null){
            return null;
        }

        ListNode prev = head;
        ListNode temp = head.next;

        while (temp != null) {
            if (temp.val == prev.val) {
                temp = temp.next;
                continue;
            }
        prev.next = temp;
        prev = temp;
        temp = temp.next;
        }
        prev.next = null;
        return head;
    }
}