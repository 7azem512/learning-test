package hazem.project11111;

import java.sql.*;
import java.time.LocalDate;
import java.time.Period;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.stream.Collectors;

class BookNotFoundException extends Exception{}
class UserNotFoundException extends Exception{}
class MaximumBooksLimitExceededException extends Exception{}
class DatabaseHandler {
    private Connection con;

    public DatabaseHandler() {
        try {
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/library", "root", "root");
        } catch (SQLException e) {
            System.err.println("Failed to connect to database!");
            e.printStackTrace();
        }
    }

    public void saveBook(book book) {
        String sql = "INSERT INTO books (isbn, title, author, available) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, book.getIsbn());
            ps.setString(2, book.getTitle());
            ps.setString(3, book.getAuthor());
            ps.setBoolean(4, book.isAvailable());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Failed to save book!");
            e.printStackTrace();
        }
    }
    public void saveUsers(user user) {
        String sql = "INSERT INTO users (id, name,address) VALUES (?, ?,?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, user.getId());
            ps.setString(2,user.getName());
            ps.setString(3, user.getAddress());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Failed to save user!");
            e.printStackTrace();
        }
    }

    public List<book> loadBooks() {
        List<book> books = new ArrayList<>();
        try (Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM books")) {
            while (rs.next()) {
                book book = new book(
                        rs.getString("isbn"),
                        rs.getString("title"),
                        rs.getString("author"));
                book.setAvailable(rs.getBoolean("available"));
                books.add(book);
                System.out.println("isbn: "+book.getIsbn()+"    title:    "+book.getTitle() +"    author:    "+book.getAuthor()+"   available:   " +book.isAvailable());
            }
        } catch (SQLException e) {
            System.err.println("Failed to load books!");
            e.printStackTrace();
        }
        return books;
    }

    public List<user> loadusers() {
        List<user> user = new ArrayList<>();
        try (Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM users")) {
            while (rs.next()) {
                user u=new user(
                        rs.getString("id"),
                        rs.getString("name"),
                        rs.getString("address"));

                user.add(u);
                System.out.println("id:  "+ u.getId() +" name: "+u.getName() +" address:  "+u.getAddress());
            }
        } catch (SQLException e) {
            System.err.println("Failed to load books!");
            e.printStackTrace();
        }
        return user;
    }

    public void closeConnection() {
        try {
            if (con != null && !con.isClosed()) {
                con.close();
            }
        } catch (SQLException e) {
            System.err.println("Failed to close connection!");
            e.printStackTrace();
        }
    }
}
class book {
    private String isbn;
    private String title;
    private String author;
    private boolean available;

    public book(String isbn, String title, String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.available = true;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}
class ReferenceBook extends book{
    private String category;

    public ReferenceBook(String isbn, String title, String author, String category) {
        super(isbn, title, author);
        this.category = category;
    }

    public String getCategory() {return category;}
}
class user{
    private String id;
    private String name;
    private String address;

    private List<book> borrowBooks =new LinkedList<>();

    public user(String id, String name, String address) {
        this.id = id;
        this.name = name;
        this.address= this.address;
    }

    public String getId() {return id;}

    public String getName() {return name;}

    public String getAddress() {
        return address;
    }

    public List<book> getBorrowBooks() {return borrowBooks;}
    public void borrowBook(book book) throws MaximumBooksLimitExceededException {
        if (borrowBooks.size()>= getMaxAllowedBooks())
            throw new MaximumBooksLimitExceededException();
        borrowBooks.add(book);
        book.setAvailable(false);
    }
    public int getMaxAllowedBooks() {
        return 3;
    }
    public double calculateFine(LocalDate dueDate){
        long daysLate = Period.between(dueDate, LocalDate.now()).getDays();
        return daysLate > 0 ? daysLate * 2.5 : 0;
    }
}
class student extends user{

    public student(String id, String name,String address) {
        super(id, name,address);
    }
    @Override
    public int getMaxAllowedBooks(){
        return 5;
    }
    @Override
    public double calculateFine(LocalDate dueDate){
        long daysLate = Period.between(dueDate, LocalDate.now()).getDays();
        return daysLate > 0 ? daysLate * 2.0 : 0;
    }
}
class Repository<T>{
    private Map<String,T> items =new ConcurrentHashMap<>();
    public void add(String id ,T item){
        items.put(id ,item);
    }
    public T get(String id ){
        return  items.get(id);
    }
    public List<T> getAll(){
        return new ArrayList<>(items.values());
    }
    public void remove(String id){
        items.remove(id);
    }
}


class library{
    private Repository<book> bookRepo=new Repository<>();
    private Repository<user> userRepo=new Repository<>();
    private List<Transaction> transactions = new CopyOnWriteArrayList<>();
    private final Lock lock=new ReentrantLock();

    public void addBock(book book){
        bookRepo.add(book.getIsbn(),book);
    }
    public void addUser(user user){
        userRepo.add(user.getId(),user);
    }
    public void borrowBoock(String isbn,String userId,LocalDate dueDate)
            throws BookNotFoundException,UserNotFoundException,MaximumBooksLimitExceededException{
        lock.lock();
        try {
            book book=bookRepo.get(isbn);
            user user=userRepo.get(userId);
            if (book== null)throw new  BookNotFoundException();
            if (user==null)throw new UserNotFoundException();
            if (!book.isAvailable())throw new BookNotFoundException();
            user.borrowBook(book);
            transactions.add(new Transaction(book, user, dueDate));


        }
        finally {
            lock.unlock();
        }
    }
    public Map<user, Long>  getTopBorrowers(){
        return transactions.stream()
                .collect(Collectors.groupingBy(
                        Transaction::getUser,
                        Collectors.counting()
                ));
    }
    public List<Transaction> getOverdueBooks(){
        return transactions.stream()
                .filter(t->t.getDueDate().isBefore(LocalDate.now()))
                .collect(Collectors.toList());
    }

}
class Transaction{
    private book book;
    private user user;
    private LocalDate borrowDate;
    private LocalDate dueDate;

    public Transaction(book book, user user, LocalDate dueDate) {
        this.book = book;
        this.user = user;
        this.borrowDate =LocalDate.now();
        this.dueDate=dueDate;
    }

    public book getBook() {
        return book;
    }

    public user getUser() {
        return user;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }
}
class LibraryCLI{
    private library library=new library();
    private Scanner input =new Scanner(System.in);
    public void start(){
        while (true){
            System.out.println("\nwelcome to library");
            System.out.println("1. add book");
            System.out.println("2. borrow book");
            System.out.println("3. show all books ");
            System.out.println("4. View overdue books");
            System.out.println("5. add user ");
            System.out.println("6.view all users ");
            System.out.println("7. exit ");


            int choice = input.nextInt();
            input.nextLine();
            switch (choice){
                case 1:
                    addBookCLI();
                    break;
                case 2:
                    borrowBookCLI();
                    break;
                case 3:
                    viewAllBooks();
                    break;
                case 4:
                    showOverdueBooks();
                    break;
                case 5:
                    addUserCLI();
                    break;
                case 6:
                   viewAllusers();
                   break;

                case 7:
                    return;
                default:
                    System.out.println("اختيار غير صحيح");
            }
        }
    }
    private void viewAllBooks(){
       DatabaseHandler view=new DatabaseHandler();

        view.loadBooks();

    }
    private void viewAllusers(){
        DatabaseHandler view=new DatabaseHandler();

        view.loadusers();

    }
    private void addBookCLI(){
        System.out.println("enter isbn ");
        String isbn=input.nextLine();
        System.out.println("enter address ");
        String address=input.nextLine();
        System.out.println("enter author");
        String author =input.nextLine();
        book book=new book(isbn,address,author);
        library.addBock(book);
        DatabaseHandler save=new DatabaseHandler();
        save.saveBook(book);
        System.out.println("The book has been added successfully!");

    }
    private void addUserCLI(){
        System.out.println("enter id ");
        String id=input.nextLine();
        System.out.println("enter name ");
        String name=input.nextLine();
        System.out.println("enter address");
        String address =input.nextLine();
        user user=new user(id,name,address);
        library.addUser(user);
        DatabaseHandler save=new DatabaseHandler();
        save.saveUsers(user);
        System.out.println("The user has been added successfully!");

    }

    private void borrowBookCLI(){
        System.out.println("Enter the book's ISBN");
        String isbn=input.nextLine();
        System.out.println("enter user id ");
        String userId =input.nextLine();
        System.out.println("Enter due date (YYYY-MM-DD):");
        LocalDate dueDate = LocalDate.parse(input.nextLine());
        try {
            library.borrowBoock(isbn,userId,dueDate);
        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
    private void showOverdueBooks(){
        List<Transaction> Overdue=library.getOverdueBooks();
        if (Overdue.isEmpty()){
            System.out.println("No overdue books");
        }
        else {
            Overdue.forEach(t->
                    System.out.println("isbn: "+t.getBook().getIsbn()+
                            "| user name: "+t.getUser().getName()+
                            "| Due Date: "+t.getDueDate()));
        }
    }
}

public class mainClass {
    public static void main(String[] args) {
        LibraryCLI cli=new LibraryCLI();
        cli.start();
    }
}