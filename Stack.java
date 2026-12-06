/**
 * Implements a generic stack.  
 * 
 * @author Daniel Millman   
 * @version 12/6/26
 */
public class Stack<E> implements StackInterface<E>
{
    private class Node<E>
    {
        private E value;
        private Node<E> next;

        public Node(E value, Node<E> next)
        {
            this.value = value;
            this.next = next;
        }
    }

    private Node<E> head;

    public Stack()
    {
        head = null;
    }

    //add the required methods here
    public void push(E element){
        if(head == null){
            head = new Node<E>(element, null);
        }
        else{
            Node<E> addNode = new Node(element, head);
            head = addNode;
        }
    }

    public E pop(){
        E retVal = head.value;
        head = head.next;
        return retVal;
    }

    public E peek(){
        return head.value;
    }

    public boolean isEmpty(){
        return head == null ? true : false;
    }

    public void clear(){
        head = null;
    }
}
