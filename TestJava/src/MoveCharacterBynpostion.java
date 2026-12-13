import java.util.*;

public class MoveCharacterBynpostion {

public static boolean defineRotationString(String input, String outputString)
{
   if (input.length() != outputString.length()) return false;   // quick rejection

    int n = input.length();
    for (int k = 0; k < n; k++) {
        String result = input.substring(k) + input.substring(0, k);
        if (result.equals(outputString)) {
            return true;
        }
    }
    return false;    
}
public static void main(String[]args)
{
    Scanner sc = new Scanner(System.in);
    System.out.println("Please enter the string : ");
    String inputString = sc.nextLine();
    System.out.println("Please enter the output string : ");
    String outpuString = sc.nextLine();
    boolean isTrue  = defineRotationString(inputString, outpuString);
    System.out.println(isTrue);
}    
}
