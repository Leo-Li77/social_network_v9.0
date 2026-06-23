package utils;

import controllers.NewsFeed;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class UtilitiesTest {

    @Test
    public void testNewsFeedFileName() {
        // 验证 NewsFeed 实现 ISerializer 接口时，文件名是否正确
        NewsFeed feed = new NewsFeed();
        assertEquals("posts.txt", feed.fileName(), "文件名应当是 posts.txt");
    }
}