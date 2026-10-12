import java.util.*;

public class MinimumWindowSubString{



public static String minimumIncludedSubString(String[] names)
{
    String N = names[0];
    String K = names[1];

    int[] frequencyArray = new int[256];
    int[] windowArray = new int[256];
    for(char ch : K.toCharArray())
    {
        frequencyArray[ch]++;
    }

    int right = 0, left = 0;
    int requireLength = K.length();
    int finalLength = 0;
    int minLength = Integer.MAX_VALUE;
    int minStart = 0;

    while(right < N.length())
    {
        char rightChar = N.charAt(right);
        windowArray[rightChar]++;

        if(frequencyArray[rightChar] > 0 && windowArray[rightChar] <= frequencyArray[rightChar])
        {
            finalLength++;
        }

        while(finalLength == requireLength)
        {
            int currentLength = right - left + 1;
            if(currentLength < minLength)
            {
                minLength = currentLength;
                minStart = left;
            }

            char leftChar = N.charAt(left);
            windowArray[leftChar]--;

            if(frequencyArray[leftChar] > 0 && windowArray[leftChar] < frequencyArray[leftChar])
            {
                finalLength--;
            }
            left++;
        }
        right++;
    }

    if(minLength == Integer.MAX_VALUE) return "";
    return N.substring(minStart, minStart + minLength);
}
	
	public static void main(String[]args)
	{
		String[] names = new String[]{"aaabaaddae", "aed"};
		String result = minimumIncludedSubString(names);
		System.out.println(result);
		
	}




}