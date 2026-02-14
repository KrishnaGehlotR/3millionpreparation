package org.dev.krg;

import java.util.ArrayList;
import java.util.List;

public class Demo037 {
    public static void main(String[] args) {

        // 8,3,4,12,5,6
        // binary sort, searching and sorting, Collections
        // time complexity, space complexity, recursion

        // int[] subset = new int[]{1,2,3};
        // O/p: {1},{1,2},{1,3},{2},{2,3},{3},{1,2,3}




        /*// To check number is palindrome ex: 121, 12321
        int originalNum = 12321;
        int number = originalNum;
        int revNum = 0;
        while(number!=0){
            int num = number % 10;
            revNum = revNum * 10 + num;
            number = number / 10;
        }

        if(originalNum == revNum){
            System.out.println(originalNum +" is palindrom");
        }
        else{
            System.out.println(number +" is not palindrom");
        }*/


        int subset[] = {1,2,3};
       // current = {1}

        findSubset(subset, 0, new ArrayList<>());
    }

    static void findSubset(int[] nums, int startIndex, List<Integer> current){
        ArrayList<List<Integer>> subsets = new ArrayList<List<Integer>>();
        if(startIndex==nums.length){
            subsets.add(new ArrayList<>(current));
        }
        // Exclude
        findSubset(nums,startIndex+1,current);
        current.add(nums[startIndex]);// Include
        findSubset(nums,startIndex+1,current);
        current.remove(current.size()-1);

        for(List<Integer> subs:subsets){
            System.out.println(subs);
        }
    }
}
