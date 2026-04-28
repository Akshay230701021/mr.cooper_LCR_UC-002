import java.util.*;

public class Library_Management_System
{
    public static void main(String[] arg)
    {
        Scanner sc = new Scanner(System.in);
        List<Book> bookrecord = new ArrayList<>();
        List<Member> memberrecord = new ArrayList<>();
        List<Librarian> librarianrecord = new ArrayList<>();
        int isbn = 1, memberid = 1, staffid =1;
        Book book1 = new Book(isbn++, "new world" ,"AK" , "advanture" , 10);
        bookrecord.add(book1);
        System.out.println(bookrecord.getFirst());
        

        Member member1 = new Member(memberid++, "AK", "ak@gmail.com");
        memberrecord.add(member1);
        System.out.println(memberrecord.getFirst());

        Librarian staff1 = new Librarian(staffid++, "kumar");
        librarianrecord.add(staff1);
        System.out.println(librarianrecord.getFirst());

        boolean opstatus = true;
        while(opstatus)
        {
            System.out.println("1.ADD BOOK");
            System.out.println("2.ADD MEMBER");
            System.out.println("3.ADD STAFF");
            System.out.println("4.EXIT");
            System.out.println("Enter your choice:");
            int choice = sc.nextInt();

            if(choice == 1)
            {
                String dummy = sc.nextLine();
                System.out.print("ENTER AUTHOR NAME:");
                String author = sc.nextLine();
                System.out.print("Enter BOOK TITLE:");
                String name = sc.nextLine();
                System.out.print("ENTER GENRE:");
                String genere = sc.nextLine();
                System.out.print("ENTER QUANTITY:");
                int quantity = sc.nextInt();
                Book book = new Book(isbn++, name ,author , genere , quantity);
                bookrecord.add(book);
                System.out.print(bookrecord.getLast());

            }
            else if( choice == 2){
                String dummy = sc.nextLine();
                System.out.println("ENTER MEMBER NAME:");
                String name = sc.nextLine();
                System.out.println("ENTER EMAIL:");
                String email = sc.nextLine();

                Member member = new Member(memberid++, name, email);
                memberrecord.add(member);
                System.out.println(memberrecord.getLast());
            }
            else if(choice == 3)
            {
                String dummy = sc.nextLine();
                System.out.println("ENTER STAFF NAME:");
                String name = sc.nextLine();
                Librarian staff = new Librarian(staffid++, name);
                librarianrecord.add(staff);
                System.out.println(librarianrecord.getLast());
            }
            else{
                opstatus = false;
                System.out.println("EXITING");
            }
        }
         
    }
}

class Date
{
    private int day;
    private int month;
    private int year;

    public Date(String date)
    {
        String[] d  =  date.split(" ");
        this.day = Integer.parseInt(d[0]);
        this.month = Integer.parseInt(d[1]);
        this.year = Integer.parseInt(d[2]);
    }

    public int getDay()
    {
        return day;
    }

    public int getMonth()
    {
        return month;
    }

    public int getYear()
    {
        return year;
    }
}
class Book
{
    private int isbn;
    private String title;
    private String author;
    private String genre;
    private boolean status = true;
    private int quantity;
    public Book(int isbn, String title,String author , String genre , int quantity)
    {
        if(title == null || title.isEmpty())
        {
            throw new IllegalArgumentException("Invalid title!");
        }
        if(author == null || author.isEmpty())
        {
            throw new IllegalArgumentException("Invalid author!");
        }
        if(title == genre || genre.isEmpty())
        {
            throw new IllegalArgumentException("Invalid genre!");
        }
        if(quantity <0 )
        {
            throw new IllegalArgumentException("Invalid quantity!");
        }
        
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.isbn = isbn;
        this.quantity = quantity;
        System.out.println("Book Added");
    }

    public boolean checkAvailability()
    {
        return status;
    }

    public boolean updateStatus()
    {
        if(quantity == 0)
        {
            System.out.println("Book unavailable!");
            status = false;
            return false;
        }

        quantity--;
        return true;        
    }

    public String getName()
    {
        return title;
    }

    public String getGenre()
    {
        return genre;
    }

    public String getAuthor()
    {
        return author;
    }

    public int getQuantity()
    {
        return quantity;
    }

    public int getIsbn()
    {
        return isbn;
    }
}

class Member
{
    private int memberId;
    private String name ;
    private String email;
    private List<String> activeBorrows = new ArrayList<>();
    private int fines = 0;

    public Member(int memberId , String name, String email)
    {
        if(name == null || name.isEmpty())
        {
            throw new IllegalArgumentException("Invalid member name!");
        }

        if(email == null || email.isEmpty())
        {
            throw new IllegalArgumentException("Invalid email!");
        }

        this.memberId = memberId;
        this.name = name;
        this.email = email;
        System.out.println("Member added");
    }

    public boolean borrowBook(Book book)
    {
        if(book.checkAvailability())
        {
            activeBorrows.add(book.getName());
            return true;
        }
        return false;
    }

    public boolean returnBook(Book book)
    {
        if(activeBorrows.contains(book.getName()))
        {
            activeBorrows.remove(String.valueOf(book.getName()));
            return true;
        }
        return false;
    }

    

    public int getMemberId()
    {
        return memberId;
    }

    public String getName()
    {
        return name;
    }

    public String getEmail()
    {
        return email;
    }

    public List<String> getActiveBorrows()
    {
        return activeBorrows;
    }

    public int getFine()
    {
        return fines;
    }

}

class BorrowRecord
{
    private int recordId;
    private int memberId;
    private int isbn;
    private Date issuDate;
    private Date dueDate;
    private Date returnDate;
    
    public BorrowRecord(int recordId , int memberId , int isbn , Date issuDate , Date dueDate , Date returnDate)
    {
        this.recordId = recordId;
        this.memberId = memberId;
        this.isbn = isbn;
        this.issuDate = issuDate;
        this.dueDate = dueDate;
        this.returnDate = returnDate;

    }

    

    public int getRecordId()
    {
        return recordId;
    }

    public int getIsbn()
    {
        return isbn;
    }

    public int getMemberId()
    {
        return memberId;
    }

    public String getDueDate()
    {
        return (dueDate.getDay()+"/"+dueDate.getMonth()+"/"+dueDate.getYear());
    }
    public String getIssueDate()
    {
        return (issuDate.getDay()+"/"+issuDate.getMonth()+"/"+issuDate.getYear());
    }
    public String getReturnDate()
    {
        return (returnDate.getDay()+"/"+returnDate.getMonth()+"/"+returnDate.getYear());
    }

}

class Librarian
{
    private int staffId;
    private String name;

    public Librarian(int  staffId , String name)
    {
        if(name == null || name.isEmpty())
        {
            throw new IllegalArgumentException("Invalid staff name!");
        }
        this.staffId = staffId;
        this.name = name;

        System.out.println("Staff added");
    }

    public int getStaffId()
    {
        return staffId;
    }

    public String getStaffName()
    {
        return name;
    }

}

class FinePolicy
{
    private int ratePerDay;
    private int maxFine = 500;
    private int gracePeriod;

    public FinePolicy(int ratePerDay , int maxFine , int gracePeriod)
    {
        if(ratePerDay < 0)
        {
            throw new IllegalArgumentException("Invalid ratePerDay");
        }

        if(maxFine < 0)
        {
            throw new IllegalArgumentException("Invaild max fine!");
        }

        if(gracePeriod < 0 )
        {
            throw new IllegalArgumentException("Invalid Grace period!");
        }
    }
}