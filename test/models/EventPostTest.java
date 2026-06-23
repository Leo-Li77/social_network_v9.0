package models;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class EventPostTest {

    @Test
    public void testEventPostCreation() {
        EventPost post = new EventPost("Admin", "Tech Conf", 99.9);
        assertEquals("Admin", post.getAuthor());
        assertEquals("Tech Conf", post.getEventName());
        assertEquals(99.9, post.getEventCost());
    }

    @Test
    public void testToFileString() {
        EventPost post = new EventPost("Admin", "Meetup", 0.0);
        // 格式: EVT|Author|EventName|Cost
        assertEquals("EVT|Admin|Meetup|0.0", post.toFileString());
    }

    @Test
    public void testFromFileParts() {
        String[] parts = {"EVT", "HR", "Interview", "150.5"};
        EventPost post = EventPost.fromFileParts("HR", parts);

        assertNotNull(post);
        assertEquals("Interview", post.getEventName());
        assertEquals(150.5, post.getEventCost());
    }
}