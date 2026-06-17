import java.util.*;
public class LibraryManagementSystem
{
   static Scanner sc = new Scanner(System.in);
   static ArrayList<Book> books = new ArrayList<>();
public static void addBook(int bookId, String bookAuthor,String bookName, int bookPrice)
    {
        Book b = new Book(bookId, bookAuthor, bookName, bookPrice);
        books.add(b);
        System.out.println("Book Added Successfully");
    }

    public static void displayBooks()
    {
        if(books.isEmpty())
        {
            System.out.println("No Books are Available");
            return;
        }

        System.out.println( "BOOK DETAILS");

        for(Book b : books)
        {
            System.out.println("Book ID : " + b.bookId);
            System.out.println("Book Name : " + b.bookName);
            System.out.println("Book Author : " + b.bookAuthor);
            System.out.println("Book Price : " + b.bookPrice);
            System.out.println("Issued : " + b.issued);
        }
    }

    public static void searchBook(int id)
    {
        for(Book b : books)
        {
            if(b.bookId == id)
            {
                System.out.println("Book Found");
                System.out.println("Book ID : " + b.bookId);
                System.out.println("Book Name : " + b.bookName);
                System.out.println("Book Author : " + b.bookAuthor);
                System.out.println("Book Price : " + b.bookPrice);
                System.out.println("Issued : " + b.issued);
                return;
            }
        }

        System.out.println("Book is  Not Found");
    }

    public static void issueBook(int id)
    {
        for(Book b : books)
        {
            if(b.bookId == id)
            {
                if(!b.issued)
                {
                    b.issued = true;
                    System.out.println("Book Issued Successfuully");
                }
                else
                {
                    System.out.println("Book Already Issued");
                }
                return;
            }
        }

        System.out.println("Book Not Found");
    }

    public static void returnBook(int id)
    {
        for(Book b : books)
        {
            if(b.bookId == id)
            {
                if(b.issued)
                {
                    b.issued = false;
                    System.out.println("Book Returned Successfully");
                }
                else
                {
                    System.out.println("Book Was Not Issued");
                }
                return;
            }
        }

        System.out.println("Book Not Found");
    }

    public static void deleteBook(int id)
    {
        Iterator<Book> itr = books.iterator();

        while(itr.hasNext())
        {
            Book b = itr.next();

            if(b.bookId == id)
            {
                itr.remove();
                System.out.println("Book Deleted Successfully");
                return;
            }
        }

        System.out.println("Book Not Found");
    }
 public static void main(String[] args)
    {
        int choice;
 do
    {
      System.out.println( "LIBRRY MANAGEMENT SYSTEM");
            System.out.println("1.Add Boook");
            System.out.println("2.Display Books");
            System.out.println("3.Search Book");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. Delete Book");
            System.out.println("7. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch(choice)
            {
                case 1:

                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Book Author: ");
                    String author = sc.nextLine();

                    System.out.print("Enter Book Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Book Price: ");
                    int price = sc.nextInt();

                    addBook(id, author, name, price);
                    break;

                case 2:
                    displayBooks();
                    break;

                case 3:
                    System.out.print("Enter Book ID to Search: ");
                    id = sc.nextInt();
                    searchBook(id);
                    break;

                case 4:
                    System.out.print("Enter Book ID to Issue: ");
                    id = sc.nextInt();
                    issueBook(id);
                    break;

                case 5:
                    System.out.print("Enter Book ID to Return: ");
                    id = sc.nextInt();
                    returnBook(id);
                    break;

                case 6:
                    System.out.print("Enter Book ID to Delete: ");
                    id = sc.nextInt();
                    deleteBook(id);
                    break;

                case 7:
                    System.out.println("Thank You");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while(choice != 7);
    }
}