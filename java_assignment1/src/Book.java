public class Book {
    private String  title;
    private String  author;
    private int year;
    private int id;
    private boolean available;
    private static int idGen = 1;




    public Book(String title, String author, int year) {

        setAuthor(author);
        setTitle(title);
        setYear(year);
        this.id = idGen++;
        this.available = true;

    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        if (title == null) {
            throw new IllegalArgumentException("Title cannot be null");
        }
        this.title = title;
    }
    public String getAuthor() {
        return author;
    }
    public void setAuthor(String author) {
        if (author == null) {
            throw new IllegalArgumentException("Author cannot be null");
        }
        this.author = author;
    }
    public int getYear() {
        return year;
    }
    public void setYear(int year) {
        if (year < 1500 || year > 2025) {
            throw new IllegalArgumentException("year must be in a reasonable range, e.g. 1500 <= year <= currentYear.");
        }
        this.year = year;
    }
    public void setAvailable(boolean available) {
        this.available = available;
    }

    public boolean isAvailable() {
        return available;
    }

    public void markAsBorrowed() {
        this.available = false;
    }

    public void markAsReturned() {
        this.available = true;
    }
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", year=" + year +
                ", available=" + (available ? "Yes" : "No") +
                '}';
    }



}
