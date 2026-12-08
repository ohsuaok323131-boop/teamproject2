package GUI;

import CoreEngine.Library;
import javax.swing.*;

/**
 * MainFrame : NewLibMS의 메인 창. 창 제목에 도서관 이름을 표시하고, 메뉴와 기능 패널들이 들어 있는 MainPanel을 붙임.
 *
 * @author (2025957111 김가희)
 * @version (2026.12.08)
 */
public class MainFrame extends JFrame
{
    /**
     * MainFrame 클래스의 객체 생성자. 창 제목, 크기를 정하고 MainPanel을 붙여 화면에 띄운다
     *
     * @param  library  프로그램에서 사용할 도서관
     */
    public MainFrame(Library library)
    {
        setTitle("NewLibMS - "+library.getName());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setContentPane(new MainPanel(library));
        setSize(500, 450);
        setVisible(true);
    }
}