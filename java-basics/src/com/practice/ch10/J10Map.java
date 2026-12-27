package com.practice.ch10;

import com.practice.common.Check;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;

/**
 * J10-2 · Java-10 集合：Map 分支
 * 文档对 Map 的四种实现描述：
 *   HashMap           无序，或者说不保证顺序
 *   LinkedHashMap     按照插入顺序进行排序
 *   TreeMap           按照 key 的 unicode 或者数字本身进行排序
 *   ConcurrentHashMap 线程安全的 map
 */
public class J10Map {

    /** 用 HashMap 统计每个单词出现的次数；words 为 null 或空数组返回空 Map。 */
    public static Map<String, Integer> countWords(String[] words) {
        // TODO
        return new HashMap<String, Integer>();
    }

    /** 用 LinkedHashMap 统计，并保持 key 首次出现的顺序。 */
    public static Map<String, Integer> countWordsKeepOrder(String[] words) {
        // TODO
        return new LinkedHashMap<String, Integer>();
    }

    /** 用 TreeMap 统计，key 按字典序（unicode）排序。 */
    public static Map<String, Integer> countWordsSorted(String[] words) {
        // TODO
        return new TreeMap<String, Integer>();
    }

    /** 用线程安全的 ConcurrentHashMap 统计。 */
    public static Map<String, Integer> countWordsConcurrent(String[] words) {
        // TODO
        return new ConcurrentHashMap<String, Integer>();
    }

    /**
     * 返回 value 最大的 key；value 相同取字典序更小的 key；空 Map 或 null 返回 null。
     * 示例：{java=3, mysql=1} -> "java"；{b=2, a=2} -> "a"
     */
    public static String topKey(Map<String, Integer> map) {
        // TODO: 提示——Integer 比较用 equals / compareTo，不要用 ==
        return null;
    }

    public static void main(String[] args) {
        Check.begin("J10 集合：Map 的四种实现");

        String[] words = {"redis", "java", "mysql", "java", "redis", "java"};

        Map<String, Integer> expected = new HashMap<String, Integer>();
        expected.put("java", 3);
        expected.put("redis", 2);
        expected.put("mysql", 1);
        Check.eq("HashMap countWords", countWords(words), expected);
        Check.eq("HashMap countWords(null)", countWords(null), new HashMap<String, Integer>());

        Map<String, Integer> keepOrder = countWordsKeepOrder(words);
        Check.eq("LinkedHashMap 按首次出现顺序",
                new ArrayList<String>(keepOrder.keySet()), Arrays.asList("redis", "java", "mysql"));
        Check.eq("LinkedHashMap 计数正确", keepOrder.get("java"), 3);

        Map<String, Integer> sorted = countWordsSorted(words);
        Check.eq("TreeMap 按 key 字典序",
                new ArrayList<String>(sorted.keySet()), Arrays.asList("java", "mysql", "redis"));
        Check.isTrue("countWordsSorted 返回的是 TreeMap", sorted instanceof TreeMap);
        Check.eq("TreeMap 计数正确", sorted.get("redis"), 2);

        Map<String, Integer> concurrent = countWordsConcurrent(words);
        Check.isTrue("countWordsConcurrent 返回的是 ConcurrentHashMap", concurrent instanceof ConcurrentHashMap);
        Check.eq("ConcurrentHashMap 计数正确", concurrent.get("redis"), 2);
        Check.isTrue("ConcurrentHashMap 支持 null 入参返回空 Map", countWordsConcurrent(null).isEmpty());

        Check.eq("topKey 最大值", topKey(expected), "java");
        Map<String, Integer> tie = new HashMap<String, Integer>();
        tie.put("b", 2);
        tie.put("a", 2);
        tie.put("c", 1);
        Check.eq("topKey 并列取字典序小的", topKey(tie), "a");
        Check.eq("topKey 空 Map", topKey(new HashMap<String, Integer>()), null);
        Check.eq("topKey null", topKey(null), null);

        Check.end();
    }
}
