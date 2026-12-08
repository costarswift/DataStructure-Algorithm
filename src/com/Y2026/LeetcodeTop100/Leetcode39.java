package com.Y2026.LeetcodeTop100;

import java.util.*;

public class Leetcode39 {
    public static void main(String[] args) {
        int[] candidates = new int[]{2, 3, 6, 7};
        int target = 7;
        List<List<Integer>> result = combinationSum(candidates, target);
        System.out.println(result);
    }

    public static List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();

        backTrack(res, candidates, target,0, new ArrayList<>());
        return res;

    }

    private static void backTrack(List<List<Integer>> res, int[] candidates, int target, int index, List<Integer> lists) {
        if (target < 0) {
            return;
        }
        if (target == 0) {
            // 因为集合加进去是存储的地址，因此需要拷贝成一个新集合
            ArrayList<Integer> arrayList = new ArrayList<>(lists);
            res.add(arrayList);
            return;
        }

        for (int i = index; i < candidates.length; i++) {
            int candidate = candidates[i];
            lists.add(candidate);
            backTrack(res, candidates, target - candidate, index, lists);
            lists.removeLast();
            // 为了筛选重复，选定一个元素只遍历其及其之后的元素
            index++;
        }
    }
}
