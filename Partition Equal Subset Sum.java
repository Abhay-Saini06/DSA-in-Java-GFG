
import java.util.*;

class Solution {
    static boolean equalPartition(int arr[]) {

        int total = 0;

        for(int i : arr){
            total += i;
        }

        if(total % 2 != 0){
            return false;
        }

        int target = total / 2;

        HashSet<Integer> set = new HashSet<>();
        set.add(0);

        for(int num : arr){

            HashSet<Integer> next = new HashSet<>(set);

            for(int sum : set){
                if(sum + num <= target){
                    next.add(sum + num);
                }
            }

            set = next;

            if(set.contains(target)){
                return true;
            }
        }

        return false;
    }
}
