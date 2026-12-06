import java.lang.StringBuffer;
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
        return head != null ? head.value : null;
    }

    public boolean isEmpty(){
        return head == null ? true : false;
    }

    public void clear(){
        head = null;
    }
    
    public int search(Object obj){
        int retVal = -1;
        E searchVal = (E) obj;
        if(head != null){
            boolean found = false;
            int index = 1;
            Node<E> finger = head;
            while(!found && finger != null){
                if(finger.value.equals(searchVal)){
                    found = true;
                    retVal = index;
                }
                else{
                    index++;
                    finger = finger.next;
                }
            }
        }
        return retVal;
    }

    public String toString(){
        StringBuffer retString = new StringBuffer("");
        if(head != null){
            Node<E> finger = head;
            while (finger != null){
                retString.append(finger.value);
                retString.append(" ");
                finger = finger.next;
            }
            retString.delete(retString.length() - 1, retString.length());
        }
        return retString.toString();
    }
}
