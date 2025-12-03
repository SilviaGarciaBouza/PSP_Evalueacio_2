package ad.unidad4.tarea02.data;

import java.util.List;

public class ComentPage {




    private List<Comment> comment;

    private int total;
    private int skip;
    private int limit;

    public ComentPage(List<Comment> comment, int total, int skip, int limit) {
        this.comment = comment;
        this.total = total;
        this.skip = skip;
        this.limit = limit;
    }

    @Override
    public String toString() {
        return "ComentPage{" +
                "comment=" + comment +
                ", total=" + total +
                ", skip=" + skip +
                ", limit=" + limit +
                '}';
    }
}