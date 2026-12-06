import java.util.Scanner;
/**
 * implements the stack class to create a calculator based on postfix expressions
 * 
 * @author Daniel Millman
 * @version 12/6/26
 */
public class PostFixCalculator {
    public static void main(String[] args) {
        Stack<Double> nums = new Stack<Double>();
        Scanner key = new Scanner(System.in);
        boolean done = false;
        while(!done){
            System.out.print("Enter a postfix expression or done to end: ");
            String line = key.nextLine().trim();
            if(!line.equals("done")){
                String[] sepLine = line.split(" ");
                for(int i = 0; i < sepLine.length; i++){
                    if(sepLine[i].equals("+")){
                        Double pushVal = nums.pop() + nums.pop();
                        nums.push(pushVal);
                    }
                    else if(sepLine[i].equals("-")){
                        Double val1 = nums.pop();
                        Double val2 = nums.pop();
                        Double pushVal = val2 - val1;
                        nums.push(pushVal);
                    }
                    else if(sepLine[i].equals("*")){
                        Double pushVal = nums.pop() * nums.pop();
                        nums.push(pushVal);
                    }
                    else if(sepLine[i].equals("/")){
                        Double val1 = nums.pop();
                        Double val2 = nums.pop();
                        Double pushVal = val2 / val1;
                        nums.push(pushVal);
                    }
                    else{
                        nums.push(Double.parseDouble(sepLine[i]));
                    }
                }
                System.out.println("The expression " + line + " evaluates to " + nums.pop());
                System.out.print("Press Enter to continue");
                key.nextLine();
                System.out.print('\u000C');
            }
            else{
                done = true;
            }
        }
    }
}
