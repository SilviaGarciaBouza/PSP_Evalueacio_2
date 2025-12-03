package ad.unidad4.tarea02.data;

import java.util.List;

public class PostPage {


    public List<Post> posts;

    private int total;
    private int skip;
    private int limit;

    public PostPage(List<Post> posts, int total, int skip, int limit) {
        this.posts = posts;
        this.total = total;
        this.skip = skip;
        this.limit = limit;
    }

    @Override
    public String toString() {
        return "PostPage{" +
                "posts=" + posts +
                ", total=" + total +
                ", skip=" + skip +
                ", limit=" + limit +
                '}';
    }
}