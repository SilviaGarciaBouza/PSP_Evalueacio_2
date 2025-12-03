package ad.unidad4.tarea02.data;

import java.util.List;

public  class Post {
    int id;
    String title;
    String body;
    List<String> tag;
    List<String> reaction;//seria un objeto de la clase REaction
    int views;
    int userId;

    public Post(int id, String title, String body, List<String> tag, List<String> reaction, int views, int userId) {
        this.id = id;
        this.title = title;
        this.body = body;
        this.tag = tag;
        this.reaction = reaction;
        this.views = views;
        this.userId = userId;
    }

    public Post(int id, String title) {
        this.id = id;
        this.title = title;
    }

    @Override
    public String toString() {
        return "Post{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", body='" + body + '\'' +
                ", tag=" + tag +
                ", reaction=" + reaction +
                ", views=" + views +
                ", userId=" + userId +
                '}';
    }
}
