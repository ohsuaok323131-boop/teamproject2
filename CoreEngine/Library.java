package CoreEngine;
import java.util.*;

/**
 * 도서관 전체를 관리하는 클래스. 책, 이용자, 대출기록을 저장하고 등록, 대출, 반납, 목록 정렬을 처리.
 *
 * @author (2025320012 박현서, 2025957111 김가희)
 * @version (2026.12.06)
 */
public class Library
{
    public static final int MAX_LOANS = 3;
    
    private String name;
    private ArrayList<Book> books;
    private ArrayList<Borrower> borrowers;
    private ArrayList<Loan> loans;
    
    /**
     * Library 클래스의 객체 생성자
     * 
     * @param  name  도서관 이름
     */
    public Library(String name)
    {
        this.name = name;
        books = new ArrayList<Book>();
        borrowers = new ArrayList<Borrower>();
        loans = new ArrayList<Loan>();
    }

    /**
     * 도서관 이름을 알려준다
     *
     * @return    도서관 이름
     */
    public String getName()
    {
        return name;
    }
    
    /**
     * 이용자를 등록하는데 같은 ID가 이미 있으면 등록하지 않는다
     *
     * @param  borrower  등록할 이용자
     * @return    등록했으면 true, ID가 겹쳐서 등록하지 않았으면 false
     */
    public boolean addBorrower(Borrower borrower)
    {
        if (findBorrower(borrower.getId()) != null) {
            return false;
        }
        borrowers.add(borrower);
        return true;
    }
    
    /**
     * ID로 이용자를 찾는다
     *
     * @param  id  찾을 이용자 ID
     * @return    찾은 이용자 (없으면 null)
     */
    public Borrower findBorrower(String id)
    {
        for (int i = 0; i < borrowers.size(); i++) {
            Borrower b = borrowers.get(i);
            if (b.getId().equals(id)) {
                return b;
            }
        }
        return null;
    }
    
    /**
     * 등록된 이용자 목록을 알려준다
     *
     * @return    이용자 목록
     */
    public ArrayList<Borrower> getBorrowers()
    {
        return borrowers;
    }
    
    /**
     * 책을 등록하는데 같은 ID가 이미 있으면 등록하지 않는다
     *
     * @param  book  등록할 책
     * @return    등록했으면 true, ID가 겹쳐서 등록하지 않았으면 false
     */
    public boolean addBook(Book book)
    {
        if (findBook(book.getId()) != null) {
            return false;
        }
        books.add(book);
        return true;
    }
    
    /**
     * ID로 책을 찾는다
     *
     * @param  id  찾을 도서 ID
     * @return    찾은 책 (없으면 null)
     */
    public Book findBook(String id)
    {
        for (int i = 0; i < books.size(); i++) {
            Book b = books.get(i);
            if (b.getId().equals(id)) {
                return b;
            }
        }
        return null;
    }
    
    /**
     * 등록된 책 목록을 등록한 순서대로ㅡ알려준다
     *
     * @return    책 목록
     */
    public ArrayList<Book> getBooks()
    {
        return books;
    }
    
    /**
     * 대출: 이용자가 책 한 권을 빌린다 (최대 MAX_LOANS권)
     *
     * @param  userId  빌리는 이용자 ID
     * @param  bookId  빌릴 도서 ID
     * @return    화면에 보여줄 결과 메시지
     */
    public String borrowBook(String userId, String bookId)
    {
        Borrower borrower = findBorrower(userId);
        if (borrower == null) {
            return "등록되지 않은 이용자 ID입니다.";
        }

        Book book = findBook(bookId);
        if (book == null) {
            return "등록되지 않은 도서 ID입니다.";
        }

        if (book.isLoaned()) {
            return "이미 대출 중인 책입니다.";
        }

        if (borrower.getLoanCount() >= MAX_LOANS) {
            return borrower.getName() + "님은 이미 " + MAX_LOANS + "권을 빌렸습니다.";
        }
        
        book.setLoaned(true);
        borrower.setLoanCount(borrower.getLoanCount() + 1);
        loans.add(new Loan(book, borrower));

        return borrower.getName() + "님 대출 완료 (현재 " + borrower.getLoanCount() + "권)";
    }
    
    /**
     * 반납: 빌린 책을 반납한다
     *
     * @param  bookId  반납할 도서 ID
     * @return    화면에 보여줄 결과 메시지
     */
    public String returnBook(String bookId)
    {
        Book book = findBook(bookId);
        if (book == null) {
            return "등록되지 않은 도서 ID입니다.";
        }

        Loan loan = findLoan(bookId);
        if (loan == null) {
            return "대출 중인 책이 아닙니다.";
        }

        loan.setReturned(true);
        book.setLoaned(false);
        Borrower borrower = loan.getBorrower();
        borrower.setLoanCount(borrower.getLoanCount() - 1);

        return "'" + book.getTitle() + "' 반납 완료 (" + borrower.getName() + "님)";
    }
    
    /**
     * 이미 반납한 옛날 기록은 건너뛰고 지금 대출 중인 기록 하나만 찾는다
     *
     * @param  bookId  도서 ID
     * @return    지금 대출 중인 기록 (없으면 null)
     */
    public Loan findLoan(String bookId)
    {
        for (int i = 0; i < loans.size(); i++) {
            Loan loan = loans.get(i);
            if (!loan.isReturned() && loan.getBook().getId().equals(bookId)) {
                return loan;
            }
        }
        return null;
    }
    
    /**
 * 모든 대출/반납 기록을 알려준다
     *
     * @return    대출 기록 목록
     */
    public ArrayList<Loan> getLoans()
    {
        return loans;
    }
    
    /**
     * 대출 가능한 책 목록을 알려준다 (도서 ID 오름차순)
     *
     * @return    대출 가능한 책 목록
     */
    public ArrayList<Book> getAvailableBooks()
    {
        return getSortedBooks(false);
    }
    
    /**
     * 대출 중인 책 목록을 알려준다 (도서 ID 오름차순)
     *
     * @return    대출 중인 책 목록
     */
    public ArrayList<Book> getLoanedBooks()
    {
        return getSortedBooks(true);
    }
    
    /**
     * loaned 상태가 같은 책만 골라 도서 ID 오름차순으로 돌려준다
     *
     * @param  loaned  대출 중인 책이면 true, 대출 가능한 책이면 false
     * @return    도서 ID 오름차순으로 정렬된 책 목록
     */
    private ArrayList<Book> getSortedBooks(boolean loaned)
    {
        ArrayList<String> ids = new ArrayList<String>();
        for (int i = 0; i < books.size(); i++) {
            Book b = books.get(i);
            if (b.isLoaned() == loaned) {
                ids.add(b.getId());
            }
        }
        
        Collections.sort(ids);

        ArrayList<Book> result = new ArrayList<Book>();
        for (int i = 0; i < ids.size(); i++) {
            result.add(findBook(ids.get(i)));
        }
        return result;
    }
}