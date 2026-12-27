package com.practice.ch10;

import com.practice.common.Check;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/**
 * J10-1 · Java-10 集合：Collection 分支（List / Set）
 * 文档原话：Java 中的集合就是对数据结构的封装。
 */
public class J10Collection {

    /**
     * 去重并保持首次出现的顺序；items 为 null 返回空 List。
     * 示例：["A","B","A","C","B"] -> ["A","B","C"]
     */
    public static List<String> dedupeKeepOrder(String[] items) {
        // TODO: 提示——LinkedHashSet 去重且保持插入顺序，再 new ArrayList<>(set)
        return new ArrayList<String>();
    }

    /**
     * 按单词长度降序排序；长度相同按字典序升序；words 为 null 返回空 List。
     * 示例：["Java","MySQL","Redis","Go","Spring"] -> ["Spring","MySQL","Redis","Java","Go"]
     */
    public static List<String> sortByLengthDesc(String[] words) {
        // TODO: 提示——Collections.sort(list, comparator)；长度降序，长度相同用 compareTo
        return new ArrayList<String>();
    }

    /**
     * 求两个数组的交集（去重）；任一数组为 null 视为空数组。
     * 示例：["A","B","C"] 与 ["B","C","D"] -> {"B","C"}
     */
    public static Set<String> common(String[] a, String[] b) {
        // TODO: 提示——HashSet + retainAll
        return new HashSet<String>();
    }

    public static void main(String[] args) {
        Check.begin("J10 集合：List 与 Set");

        Check.eq("dedupeKeepOrder", dedupeKeepOrder(new String[]{"A", "B", "A", "C", "B"}),
                Arrays.asList("A", "B", "C"));
        Check.eq("dedupeKeepOrder 空数组", dedupeKeepOrder(new String[]{}), Collections.emptyList());
        Check.eq("dedupeKeepOrder null", dedupeKeepOrder(null), Collections.emptyList());

        Check.eq("sortByLengthDesc",
                sortByLengthDesc(new String[]{"Java", "MySQL", "Redis", "Go", "Spring"}),
                Arrays.asList("Spring", "MySQL", "Redis", "Java", "Go"));
        Check.eq("sortByLengthDesc null", sortByLengthDesc(null), Collections.emptyList());

        Set<String> expected = new HashSet<String>(Arrays.asList("B", "C"));
        Check.eq("common 交集", common(new String[]{"A", "B", "C"}, new String[]{"B", "C", "D"}), expected);
        Check.eq("common 有一边为 null", common(new String[]{"A"}, null), Collections.emptySet());
        Check.eq("common 无交集", common(new String[]{"A"}, new String[]{"B"}), Collections.emptySet());

        Check.end();
    }
}
