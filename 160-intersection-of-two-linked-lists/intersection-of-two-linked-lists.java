/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        HashSet<ListNode> visited = new HashSet<>();
        ListNode first = headA;
        while (first != null) {
            visited.add(first);
            first = first.next;
        }
        ListNode second = headB;
        while (second != null) {
            if (visited.contains(second)) {
                return second;
            }
            second = second.next;
        }
        return null;
    }
}