package CoreEngine;


/**
 * 대출 기록 한 건을 나타내는 클래스. 어떤 책을 누가 빌렸고 반납했는지를 저장.
 *
 * @author (2025320012 박현서, 2025957111 김가희)
 * @version (2026.12.06)
 */
public class Loan
{
    private Book book;
    private Borrower borrower;
    private boolean returned;

    /**
     * Loan 클래스의 객체 생성자
     * 
     * @param  book      빌린 책
     * @param  borrower  빌린 사람
     */
    public Loan(Book book, Borrower borrower)
    {
        this.book = book;
        this.borrower = borrower;
        this.returned = false; 
    }

    /**
     * 빌린 책을 알려준다
     *
     * @return    빌린 책
     */
    public Book getBook()
    {
        return book;
    }
    
    /**
     * 빌린 사람을 알려준다.
     *
     * @return    빌린 사람
     */
    public Borrower getBorrower()
    {
        return borrower;
    }
    
    /**
     * 반납했는지 알려준다
     *
     * @return    반납했으면 true, 아직 대출 중이면 false
     */
    public boolean isReturned()
    {
        return returned;
    }
    
    /**
     * 반납 상태를 바꾼다
     *
     * @param  returned  반납하면 true
     */
    public void setReturned(boolean returned)
    {
        this.returned = returned;
    }
}