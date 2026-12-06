import java.util.Scanner;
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
        Stack binNum = new Stack<Integer>();
        while(!input.equals("done")){
            System.out.print("Enter an integer in [0, 214783647] or done to end: ");
            input = key.next();
            if(!input.equals("done")){
                boolean done = false;
                int intInput = Integer.parseInt(input);
                int bits = 0;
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
            }
            System.out.println(binNum);
            binNum.clear();
        }
    }
}
