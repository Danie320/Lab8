import java.lang.StringBuffer;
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

    /**
     * adds and element to the back of the queue
     * 
     * @param element to add to the back of queue
     */
    public void enqueue(E element){
        if(head == null){
            head = new Node<E>(element, null);
            tail = head;
        }
        else{
            Node<E> addNode = new Node(element, head);
            head.previous = addNode;
            head = addNode;
        }
    }

    /**
     * returns the front of the queue without removing it
     * 
     * @return the next in line of the queue
     */
    public E getFront(){
        return tail != null ? tail.value : null;
    }

    /**
     * returns true if the list is empty and false otherwise
     * 
     * @return true if the list is empty and false if there's data
     */
    public boolean isEmpty(){
        return tail == null ? true : false;
    }

    /**
     * removes everything in the list
     *
     */
    public void clear(){
        head = null;
        tail = null;
    }

    /**
     * dequeues the next in the queue and returns that value
     * 
     * @return the value that was taken out of the queue
     */
    public E dequeue(){
        E retVal;
        if(tail == head){
            retVal = head.value;
            head = null;
            tail = null;
        }
        else{
            retVal = tail.value;
            tail = tail.previous;
        }
        return retVal;
    }

    /**
     * returns a string of all the elements in the queue from front to back and an empty string if it's empty
     * 
     * @return a string of the elements from front of queue to back
     */
    public String toString(){
        StringBuffer ret = new StringBuffer();
        if(head != null){
            Node<E> finger = tail;
            while(finger != null){
                ret.append(finger.value);
                ret.append(" ");
                finger = finger.previous;
            }
            ret.delete(ret.length() - 1, ret.length());
        }
        return ret.toString();
    }
}
