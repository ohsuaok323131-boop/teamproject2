import CoreEngine.Library;
import GUI.MainFrame;

/**
 * MyApp : NewLibMS를 실행시키는 main 메소드가 있는 클래스. 도서관 객체를 만들고 메인 창을 띄움.
 *
 * @author (2025957111 김가희)
 * @version (2026.12.08)
 */
public class MyApp
{
    /**
     * 프로그램 시작점. 도서관을 만들고 메인 창을 띄움.
     *
     * @param  args  사용하지 않음
     */
    public static void main(String[] args)
    {
        Library library=new Library("A시립도서관");
        new MainFrame(library);
    }
}