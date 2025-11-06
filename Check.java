import java.io.*;
import java.util.*;

public class Check {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new FileReader("input.txt"));
        String line;
        int count = 0;
        
        while ((line = br.readLine()) != null) {
            String[] parts = line.split(" ");
            int[] nums = new int[parts.length];
            for (int i = 0; i < parts.length; i++) {
                nums[i] = Integer.parseInt(parts[i]);
            }
            
            boolean ok = true;
            int first = nums[1] - nums[0];
            if (first == 0) {
                continue;
            }
            boolean up = first > 0;
            
            for (int j = 0; j < nums.length - 1; j++) {
                int d = nums[j+1] - nums[j];
                if (d == 0) {
                    ok = false;
                    break;
                }
                if (up && d < 0) {
                    ok = false;
                    break;
                }
                if (!up && d > 0) {
                    ok = false;
                    break;
                }
                if (Math.abs(d) > 3 || Math.abs(d) < 1) {
                    ok = false;
                    break;
                }
            }
            
            if (ok) {
                count++;
            }
        }
        
        System.out.println(count);
        br.close();
    }
}