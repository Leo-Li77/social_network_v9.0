package models;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class PhotoPostTest {

    @Test
    public void testPhotoPostCreation() {
        PhotoPost post = new PhotoPost("Photog", "img.jpg", "Sunset");
        assertEquals("Sunset", post.getCaption());
    }

    @Test
    public void testToFileString() {
        PhotoPost post = new PhotoPost("User1", "photo.png", "My Cat");
        post.likeAPost();
        // 格式: PHO|Author|Filename|Caption|Likes
        assertEquals("PHO|User1|photo.png|My Cat|1", post.toFileString());
    }

    @Test
    public void testFromFileParts() {
        String[] parts = {"PHO", "User2", "pic.jpeg", "Vacation", "10"};
        PhotoPost post = PhotoPost.fromFileParts("User2", parts);

        assertNotNull(post);
        assertEquals("Vacation", post.getCaption());
        assertEquals(10, post.getLikes());
    }
}