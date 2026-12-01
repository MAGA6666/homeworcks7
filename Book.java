public class Book {
    private int id;
    private String title;
    private String author;
    private int year;

    public Book(int id, String title, String author, int year) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.year = year;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getYear() { return year; }

    public boolean isOld() {
        return year < 1960;
    }

    @Override
    public String toString() {
        String ageLabel = isOld() ? "старая" : "современная";
        return id + ". «" + title + "» — " + author + ", " + year + " г. (" + ageLabel + ")";
    }
}