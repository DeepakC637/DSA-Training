class Solution {
    public ListNode[] splitListToParts(ListNode head, int k) {
        ListNode[] result = new ListNode[k];
        int n =0;
        ListNode current = head;
        while(current != null){
            n++;
            current = current.next;
        }
        int baseSize = n / k;
        int extra = n % k;
        current = head;
        for(int i = 0 ; i < k ; i++){
            result[i] = current;
            int size = baseSize;
            if(extra > 0){
                size++;
                extra--;
            }
            ListNode previous =null;
            for(int j = 0; j < size;j++){
                previous = current;
                current = current.next;
            }
            if(previous != null){
                previous.next = null;
            }
        }
        return result;
    }
}
