package CoreEngine;


/**
 * Book 클래스의 설명을 작성하세요.
 *
 * @author (작성자 이름)
 * @version (버전 번호 또는 작성한 날짜)
 */
public class Book
{
    private String id;
    private String title;
    private String author;
    private boolean loaned;

    /**
     * Book 클래스의 객체 생성자
     *
     * @param  id
     * @param  title 
     * @param  author
     */
    public Book(String id, String title, String author)
    {
        this.id = id;
        this.title = title;
        this.author = author;
        this.loaned = false;
    }

    /**
     * 도서 ID를 알려준다
     *
     * @return    도서 ID
     */
    public String getId()
    {
        return id;
    }
    
    /**
     * 제목을 알려준다
     *
     * @return    제목
     */
    public String getTitle()
    {
        return title;
    }
    
    /**
     * 저자를 알려준다
     *
     * @return    저자
     */
    public String getAuthor()
    {
        return author;
    }
    
    /**
     * 대출 중인지 알려준다
     *
     * @return    대출 중이면 true, 대출 가능하면 false
     */
    public boolean isLoaned()
    {
        return loaned;
    }
    
    /**
     * 대출 상태를 바꾼다
     *
     * @param    loaned
     */
    public  void setLoaned(boolean loaned)
    {
        this.loaned = loaned;
    }
}