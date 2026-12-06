import java.util.Scanner;
import java.lang.StringBuffer;
/**
 * converts a number from decimal notation to binary based on user input
 * 
 * @author Daniel Millman
 * @version 12/6/26
 */
public class ConvertToBinary {
    public static void main(String args[]){
        String input = "";
        Scanner key = new Scanner(System.in);
        Stack<Integer> binNum = new Stack<Integer>();
        while(!input.equals("done")){
            int bits = 0;
            System.out.print("Enter an integer in [0, 214783647] or done to end: ");
            input = key.nextLine().trim();
            if(!input.equals("done")){
                boolean done = false;
                int intInput = Integer.parseInt(input);
                // find number of bits needed
                for(int i = intInput; i >= 2; i /= 2){
                    bits++;
                }
                // create stack and make binary number in reverse
                for(int i = bits; i >= 0; i--){
                    if(intInput >= Math.pow(2, i)){
                        intInput -= Math.pow(2, i);
                        binNum.push(1);
                    }
                    else{
                        binNum.push(0);
                    }
                }
                StringBuffer outBin = new StringBuffer();
                for(int i = 0; i < bits + 1; i++){
                    outBin.append(binNum.pop());
                }
                outBin.reverse();
                System.out.println("The equivalent binary number is: " + outBin);
                binNum.clear();
                System.out.print("Press Enter to continue");
                key.nextLine();
                System.out.print('\u000C');
            }
        }
    }
}
