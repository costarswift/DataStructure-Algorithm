package com.Y2026.LeetcodeTop100;

import java.util.*;

public class Leetcode22 {
    public static void main(String[] args) {
        List<String> output = generateParenthesis(3);
        System.out.println(output);
    }

    public static List<String> generateParenthesis(int n) {
        List<String> res = new ArrayList<>();
        backtrack(res, new StringBuilder(), 0, 0, n);
        return res;
    }

    private static void backtrack(List<String> res, StringBuilder sb, int left, int right, int n) {
        // 长度等于 2n，得到一组合法结果
        if (sb.length() == 2 * n) {
            res.add(sb.toString());
            return;
        }

        // 左括号还没放够，可以放左括号
        if (left < n) {
            sb.append('(');
            backtrack(res, sb, left + 1, right, n);
            sb.deleteCharAt(sb.length() - 1);
        }
        // 右括号数量少于左括号，才可以放右括号（保证合法）
        if (right < left) {
            sb.append(')');
            backtrack(res, sb, left, right + 1, n);
            sb.deleteCharAt(sb.length() - 1);
        }
    }
}
