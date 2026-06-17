public class Book
{
  int bookId;
   String bookAuthor;
    String bookName;
    int bookPrice;
    boolean issued = false;

    public Book(int bookId, String bookAuthor, String bookName, int bookPrice)
    {
        this.bookId = bookId;
        this.bookAuthor = bookAuthor;
        this.bookName = bookName;
        this.bookPrice = bookPrice;
    }
}