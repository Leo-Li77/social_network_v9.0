package controllers;

import models.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.*;
import java.util.List;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

/**
 * NewsFeed 单元测试类
 * 重点解决：System.in 阻塞导致的测试超时问题
 */
public class NewsFeedTest {

    // 保存原始的系统输入输出流，以便测试后恢复
    private final InputStream originalIn = System.in;
    private final PrintStream originalOut = System.out;
    private ByteArrayOutputStream outContent;

    @BeforeEach
    public void setUpStreams() {
        outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
    }

    @AfterEach
    public void restoreStreams() {
        System.setIn(originalIn);
        System.setOut(originalOut);
    }

    /**
     * 辅助方法：向 System.in 注入模拟数据
     * 注意：必须确保 input 字符串包含足够的换行符 \n，以对应代码中的 nextLine/nextInt 调用次数
     */
    private void provideInput(String data) {
        InputStream testIn = new ByteArrayInputStream(data.getBytes());
        System.setIn(testIn);
    }

    @Test
    public void testAddPostSequence() {
        // 1. 准备输入数据
        // 假设 addPost 内部逻辑如下：
        // - 询问类型 (1=Message, 2=Photo, 3=Event) -> 输入 "1"
        // - 询问作者 -> 输入 "Alice"
        // - 询问内容 -> 输入 "Hello World"
        // 每次输入后必须有 \n 模拟回车
        String input = "1\nAlice\nHello World\n";
        provideInput(input);

        NewsFeed feed = new NewsFeed();

        // 2. 执行测试
        // 为了防止阻塞，我们只调用一次 addPost，确保输入刚好够用
        boolean result = feed.addPost();

        // 3. 验证结果
        assertTrue(result, "添加帖子应该返回 true");

        // 4. 验证内部状态 (使用反射或 getter)
        try {
            // 尝试通过反射获取 posts 列表大小
            java.lang.reflect.Field field = NewsFeed.class.getDeclaredField("posts");
            field.setAccessible(true);
            List<Post> posts = (List<Post>) field.get(feed);
            assertEquals(1, posts.size(), "列表中应该正好有 1 个帖子");
            assertTrue(posts.get(0) instanceof MessagePost, "添加的应该是 MessagePost 类型");
        } catch (Exception e) {
            fail("反射获取 posts 失败: " + e.getMessage());
        }
    }

    @Test
    public void testAddMultiplePosts() {
        // 模拟连续添加两个帖子：一个 Message (1)，一个 Photo (2)
        // 注意：这里需要两组完整的输入数据
        String input =
                "1\nAlice\nMsg1\n" +   // 第1个帖子：Message
                        "2\nBob\nimg.jpg\nCap\n"; // 第2个帖子：Photo (假设Photo还需要caption)

        provideInput(input);
        NewsFeed feed = new NewsFeed();

        feed.addPost(); // 消费第一组数据
        feed.addPost(); // 消费第二组数据

        try {
            java.lang.reflect.Field field = NewsFeed.class.getDeclaredField("posts");
            field.setAccessible(true);
            List<Post> posts = (List<Post>) field.get(feed);
            assertEquals(2, posts.size());
        } catch (Exception e) {
            fail(e.getMessage());
        }
    }

    @Test
    public void testInvalidInputHandling() {
        // 测试输入无效类型（例如输入 "99"），程序应能处理而不崩溃
        // 假设输入 99 后会提示错误并可能结束或重试，这里假设它优雅退出
        String input = "99\n";
        provideInput(input);

        NewsFeed feed = new NewsFeed();
        // 如果代码中有 switch-case 处理默认情况，这应该不会抛出异常
        assertDoesNotThrow(() -> feed.addPost());
    }
}