package org.dev.krg;

import java.util.*;
import java.util.stream.Collectors;

class Student{
    String name;
    String classes;
    int age;
}
public class Demo038 {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();
        students.stream().filter(s-> s.age>0).collect(Collectors.groupingBy(s -> s.classes));


        /*int[] nums = {1,2,3,4,5,6,0,-1,-2,1};
        int target = 3;

        Set<List<Integer>> uniquePairSum = findUniquePairSum(nums, target);
        for(List<Integer> up:uniquePairSum){
            System.out.println(up);
        }*/
    }

    public static Set<List<Integer>> findUniquePairSum(int[] nums, int target){
        Set<Integer> pair = new HashSet<>();//o(1)
        Set<List<Integer>> uniquePairs = new HashSet<>();

        for(int num:nums){
            int sum = target -num;
            if(pair.contains(sum)){
                List<Integer> pairList = Arrays.asList(num, sum);
                Collections.sort(pairList);// o(1)
                uniquePairs.add(pairList);
            }
            pair.add(num);
        }
        return uniquePairs;
    }
}
//o(n)