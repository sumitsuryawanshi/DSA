package DSA3;

class ListNode{
    int value;
    ListNode next;
    public ListNode(int value){
        this.value=value;
        this.next=null;
    }
}
public class LinkedList2 {
    static void main() {

    }

    public ListNode partition(ListNode head, int B){
        ListNode lessDummy=new ListNode(0);
        ListNode greaterDummy=new ListNode(0);

        ListNode less=lessDummy;
        ListNode greater=greaterDummy;

        ListNode current=head;
        while(current!=null){
            if(current.value<B){
                less.next=current;
                less=less.next;
            }else{
                greater.next=current;
                greater=greater.next;
            }
            current=current.next;

        }
        // Important: Set the end of greater list to null
        // to avoid cycles
        greater.next=null;
        
        less.next=greaterDummy.next;
        return lessDummy.next;
    }
}
