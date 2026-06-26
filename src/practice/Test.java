package practice;


import java.util.List;

public class Test {
    static class ListNode {
        public int val;
        public ListNode next;

        public ListNode(int val) {
            this.val = val;
            this.next = null;
        }
    }

    static void main(String[] args) {
        int[] A = {1, 2, 3, 4, 5};
        printList(createList(A));
        System.out.println();
//        printList(reverseList(createList(A)));
//        int B = 3;
//        int C = 5;
//        printList(insert(createList(A), B, C));
//        printList(deleteNode(createList(A), 4));
//        printList(removeDuplicate(createList(A)));

//        printList(removeNthFromLast(createList(A),2));
        printList(reverseList2(createList(A), 3, 4));
    }

    private static ListNode reverseList2(ListNode head, int A, int B) {
        if (head == null) {
            return head;
        }
        ListNode current = head;
        ListNode prev = null, next = null;
        for (int i = A; i <= B; i++) {
            next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }
        return prev;
    }

    private static ListNode removeNthFromLast(ListNode head, int B) {
        if (head == null) {
            return head;
        }
        int length = 0;
        ListNode current = head;
        while (current != null) {
            length++;
            current = current.next;
        }
        if (B >= length) {
            return head.next;
        }

        int steps = length - B;
        ListNode temp = head;
        for (int i = 1; i < steps; i++) {
            if (temp.next != null) {
                temp = temp.next;
            }
        }
        if (temp.next != null) {
            temp.next = temp.next.next;
        }
        return head;
    }

    private static ListNode removeDuplicate(ListNode head) {
        if (head == null) {
            return head;
        }
        ListNode current = head;
        while (current.next != null) {
            if (current.val == current.next.val) {
                current.next = current.next.next;
            } else {
                current = current.next;
            }
        }
        return head;
    }

    private static ListNode deleteNode(ListNode head, int position) {
        if (head == null) {
            return head;
        }
        if (position == 0) {
            return head.next;
        }
        ListNode current = head;
        for (int i = 1; i < position; i++) {
            if (current.next != null) {
                current = current.next;
            }
        }
        if (current.next != null) {
            current.next = current.next.next;
        }
        return head;
    }

    private static ListNode insert(ListNode head, int value, int position) {
        ListNode newNode = new ListNode(value);
        if (head == null) {
            return newNode;
        }

        if (position == 0) {
            newNode.next = head;
            return newNode;
        }

        ListNode current = head;
        for (int i = 1; i < position; i++) {
            if (current.next != null) {
                current = current.next;
            }
        }
        newNode.next = current.next;
        current.next = newNode;
        return head;
    }

    private static ListNode reverseList(ListNode head) {
        ListNode prev = null, current = head, next = null;

        while (current != null) {
            next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }

        return prev;
    }

    public static ListNode createList(int[] A) {
        ListNode head = new ListNode(A[0]);
        ListNode current = head;
        for (int i = 1; i < A.length; i++) {
            current.next = new ListNode(A[i]);
            current = current.next;
        }
        return head;
    }

    private static void printList(ListNode head) {
        while (head != null) {
            System.out.print(head.val + " -> ");
            head = head.next;
        }
        System.out.print("null");
    }


}

