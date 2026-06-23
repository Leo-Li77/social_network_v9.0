package models;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class MessagePostTest {

    @Test
    public void testMessagePostCreation() {
        MessagePost post = new MessagePost("Alice", "Hello World");
        assertEquals("Alice", post.getAuthor());
        assertEquals("Hello World", post.getMessage());
        assertEquals(0, post.getLikes());
    }

    @Test
    public void testLikeAndUnlike() {
        MessagePost post = new MessagePost("Bob", "Test Message");

        post.likeAPost();
        assertEquals(1, post.getLikes(), "点赞后数量应为 1");

        post.likeAPost();
        assertEquals(2, post.getLikes(), "再次点赞后数量应为 2");

        post.unlikeAPost();
        assertEquals(1, post.getLikes(), "取消点赞后数量应为 1");
    }

    @Test
    public void testToFileString() {
        MessagePost post = new MessagePost("Charlie", "Serialization Test");
        post.likeAPost();
        // 格式: MSG|Author|Message|Likes
        assertEquals("MSG|Charlie|Serialization Test|1", post.toFileString());
    }

    @Test
    public void testFromFileParts() {
        // 模拟从文件读取的一行数据拆分后的数组
        String[] parts = {"MSG", "Dave", "Restored Message", "5"};
        MessagePost post = MessagePost.fromFileParts("Dave", parts);

        assertNotNull(post);
        assertEquals("Restored Message", post.getMessage());
        assertEquals(5, post.getLikes());
    }
}