public class Book extends LibraryItem {
    private final String author;


    public Book(int catalogueID, String title, String author) {
        super(catalogueID, title, "Book", 0.50);
        if (author == null || author.isBlank()) {
            throw new IllegalArgumentException(" Author must not be Blank");
        }
        this.author = author;
    }


    @Override
    public String getExtraDetail() {
        return "Author: " + author;
    }


    public String getAuthor() {
        return author;
    }


}
