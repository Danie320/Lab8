/**
 * Implements a generic queue.
 * 
 * @author Daniel Millman
 * @version 12/6/26
 */
public class Queue<E> implements QueueInterface<E>
{
    private class Node<E>
    {
        private E value;
        private Node<E> next;
        private Node<E> previous;

        public Node(E value, Node<E> next)
        {
            this.value = value;
            this.next = next;
            this.previous = null;
        }
    }

    private Node<E> head;
    private Node<E> tail;

    public Queue()
    {
        head = null;
        tail = null;
    }

    public void enqueue(E element){
        if(head == null){
            head = new Node<E>(element, null);
            tail = head;
        }
        else{
            Node<E> addNode = new Node(element, head);
            head = addNode;
        }
    }

    public E getFront(){
        return tail.value;
    }

    public boolean isEmpty(){
        return tail == null ? true : false;
    }

    public void clear(){
        head = null;
        tail = null;
    }
}
