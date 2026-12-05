package CoreEngine;


/**
 * Borrower 클래스의 설명을 작성하세요.
 *
 * @author (작성자 이름)
 * @version (버전 번호 또는 작성한 날짜)
 */
public class Borrower
{
    private String id;
    private String name;
    private int loanCount;

    /**
     * Borrower 클래스의 객체 생성자
     * 
     * @param  id   이용자 ID
     * @param  name 이름
     */
    public Borrower(String id, String name)
    {
        this.id = id;
        this.name = name;
        this.loanCount = 0;
    }

    /**
     * 이용자 ID를 알려준다
     *
     * @return    이용자 ID
     */
    public String getId()
    {
        return id;
    }
    
    /**
     * 이름 알려준다
     *
     * @return    이름
     */
    public String getName()
    {
        return name;
    }
    
    /**
     * 현재 빌리고 있는 책의 수를 알려준다
     *
     * @return    빌린 책 수
     */
    public int getLoanCount()
    {
        return loanCount;
    }
    
    /**
     * 빌린 책의 수를 바꾼다
     *
     * @param    새 책의 수
     */
    public void setLoanCount(int loanCount)
    {
        this.loanCount = loanCount;
    }
}