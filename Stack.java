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
    /**    
     * adds an element to the top of the stack
     * 
     * @param element to add to the stack
     */
    public void push(E element){
        if(head == null){
            head = new Node<E>(element, null);
        }
        else{
            Node<E> addNode = new Node(element, head);
            head = addNode;
        }
    }

    /**    
     * removes and returns an element at the top of the stack
     * 
     * @param element to remove from the stack
     * @return element that was removed
     */
    public E pop(){
        E retVal = head.value;
        head = head.next;
        return retVal;
    }
    /**
     * return the value at the top of the stack, if there is no values return null
     * 
     * @return top value if there is one, otherwise null
     */
    public E peek(){
        return head != null ? head.value : null;
    }
    /**    
     * return true of the stack is empty and false if there are values
     * 
     * @return true or false if the Stack is empty or not
     */
    public boolean isEmpty(){
        return head == null ? true : false;
    }

    /**
     * emptys the stack
     * 
     */
    public void clear(){
        head = null;
    }
    
    /**
     * returns the index of the item in the stack starting at index 1
     * 
     * @param obj to search for in the stack
     * @return index of the desired element in the stack
     */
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

    /**
     * returns the String version of the stack with each element followed by a space
     * 
     */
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
