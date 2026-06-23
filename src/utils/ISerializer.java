package utils;


public interface ISerializer{

    void savePosts() throws Exception;
    void loadPosts() throws Exception;

    String fileName();

}
