package ad.unidad4.tarea02.data;

public class Comment {
   public int id;
    public  String body;
    public  int postId;
        public    int likes;
    public     User user;

    public Comment(int id, String body, int postId, int likes, User user) {
        this.id = id;
        this.body = body;
        this.postId = postId;
        this.likes = likes;
        this.user = user;
    }

    @Override
    public String toString() {
        return "Comment{" +
                "id=" + id +
                ", body='" + body + '\'' +
                ", postId=" + postId +
                ", likes=" + likes +
                ", user=" + user +
                '}';
    }
}
