package com.Y2026.LeetcodeTop100;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Leetcode17 {

    public static void main(String[] args) {
        String input = "23";
        List<String> output = letterCombinations(input);
        System.out.println(output.toString());

    }

    public static List<String> letterCombinations(String digits) {
        // 数字到字母的映射
        Map<Character, char[]> map = new HashMap<>();
        map.put('2', new char[]{'a', 'b', 'c'});
        map.put('3', new char[]{'d', 'e', 'f'});
        map.put('4', new char[]{'g', 'h', 'i'});
        map.put('5', new char[]{'j', 'k', 'l'});
        map.put('6', new char[]{'m', 'n', 'o'});
        map.put('7', new char[]{'p', 'q', 'r', 's'});
        map.put('8', new char[]{'t', 'u', 'v'});
        map.put('9', new char[]{'w', 'x', 'y', 'z'});

        List<String> output = new ArrayList<>();

        backtrack(digits, 0, new StringBuilder(), output, map);

        return output;
    }

    private static void backtrack(String digits, int index, StringBuilder sb,
                           List<String> res, Map<Character, char[]> map) {
        if (index == digits.length()) {
            res.add(sb.toString());
            return;
        }

        char[] charLetters = map.get(digits.charAt(index));
        for (char charLetter : charLetters) {
            sb.append(charLetter);
            backtrack(digits, index + 1, sb, res, map);

            sb.deleteCharAt(sb.length() - 1); // 撤销选择
        }
    }
}
