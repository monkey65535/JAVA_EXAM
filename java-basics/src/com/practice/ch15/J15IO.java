package com.practice.ch15;

import com.practice.common.Check;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.Arrays;

/**
 * J15-1 · Java-15 流（I/O）
 * 文档原话：从方向上分为输入流/输出流，从数据层面上分为字节流/字符流。
 *   · 输入流：以程序为准，把外界信息（文件）读取到程序里；
 *   · 输出流：以程序为准，把程序里的信息输出到外部（生成新文件）；
 *   · 字节流：数据打碎成字节，音频、视频等二进制文件用字节流；
 *   · 字符流：对字节流的封装，更方便处理纯文本（如 txt）。
 */
public class J15IO {

    /**
     * 用字符流 BufferedReader 统计文件行数；空文件返回 0。
     * 提示：new BufferedReader(new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))
     *       用 try-with-resources 自动关闭；readLine() 返回 null 表示读完。
     */
    public static int countLines(File file) throws IOException {
        // TODO
        return -1;
    }

    /**
     * 用字符流统计“包含 keyword 的行”有多少行（同一行出现多次也只算 1 行）。
     */
    public static int countLinesContaining(File file, String keyword) throws IOException {
        // TODO
        return -1;
    }

    /**
     * 用字节流把 src 复制为 dest（src 可能是图片、音频等二进制文件），返回复制的字节总数。
     * 提示：FileInputStream / FileOutputStream + byte[8192] 缓冲数组循环读写。
     */
    public static long copyFile(File src, File dest) throws IOException {
        // TODO
        return -1L;
    }

    public static void main(String[] args) throws Exception {
        Check.begin("J15 流：字符流读文本 / 字节流复制二进制");

        File dir = new File(System.getProperty("java.io.tmpdir"));
        File txt = new File(dir, "practice-j15.txt");
        Files.write(txt.toPath(), "java mysql\ndubbo java\nredis\n".getBytes(StandardCharsets.UTF_8));

        try {
            Check.eq("countLines 3 行", countLines(txt), 3);
            Check.eq("countLinesContaining \"java\" 2 行", countLinesContaining(txt, "java"), 2);
            Check.eq("countLinesContaining 不存在的词 0 行", countLinesContaining(txt, "python"), 0);

            File empty = new File(dir, "practice-j15-empty.txt");
            Files.write(empty.toPath(), new byte[0]);
            Check.eq("空文件 0 行", countLines(empty), 0);
            empty.delete();

            // 二进制文件：包含 0、负数等字节，验证确实是用字节流而不是字符流
            byte[] bytes = new byte[20000];
            for (int i = 0; i < bytes.length; i++) {
                bytes[i] = (byte) (i % 251 - 125);
            }
            File src = new File(dir, "practice-j15-src.bin");
            File dest = new File(dir, "practice-j15-dest.bin");
            Files.write(src.toPath(), bytes);

            long copied = copyFile(src, dest);
            Check.eq("copyFile 返回字节数", copied, 20000L);
            Check.isTrue("copyFile 内容与源文件完全一致",
                    dest.exists() && Arrays.equals(Files.readAllBytes(dest.toPath()), bytes));
            src.delete();
            dest.delete();
        } finally {
            txt.delete();
        }

        Check.end();
    }
}
