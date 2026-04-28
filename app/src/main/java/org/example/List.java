package org.example;

public class List {
    private Node curr;
    private Node it;
    private Node head;

    public class Node {
        private Node parent;
        private Node next;
        public Link data;

        public Node(Link link) {
            this.data = link;
        }
    }

    public void add(Link data) {
        if (curr == null) {
            Node n = new Node(data);
            curr = n;
            it = n;
            head = n;
        }
        else {
            Node next = new Node(data);
            curr.next = next;
            next.data = data;
            next.parent = curr;
            curr = next;
        }
    }

    public Link next() {

        if (it == null) {
            return new Link("empty");
        }
        else if (it.next == null) {
            //returns to beginning
            Node out = it;
            it = head;
            return out.data;
        }
        else {
            Node out = it;
            it = it.next;
            return out.data;
        }

    }
}
