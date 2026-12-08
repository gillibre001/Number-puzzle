
import java.util.Arrays;
import java.util.Scanner;

public class Solution {

    public static void main(String[] args) {
        
        Scanner scanny= new Scanner(System.in);
        int[] nums=new int[8];
        int i=0;
        
        
        while (i<8){
            int w=scanny.nextInt();
            nums[i]=w;
            i++;
        }
        scanny.close();
        System.out.println(Arrays.toString(nums));
        
    }
}