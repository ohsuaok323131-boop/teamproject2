package GUI;
import CoreEngine.Library;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

/**
 * MainPanel : 위쪽의 메뉴 콤보박스에서 기능을 고르면 그 기능의 패널만 보여줌. 6개 패널을 같은 자리에 겹쳐두고 선택한 패널만 setVisible(true)로 보이게 함.
 *
 * @author (2025957111 김가희)
 * @version (2026.12.08)
 */
public class MainPanel extends JPanel implements ActionListener
{
    private String[] menus={"이용자 등록","도서 등록","도서 대출","도서 반납","대출 가능 목록","대출 중 목록"};
    private JComboBox<String> menuCombo;
    private JPanel[] panels;

    /**
     * MainPanel 클래스의 객체 생성자. 메뉴 콤보박스와 기능 패널 6개를 만들어 붙임.
     *
     * @param  library  각 패널에서 사용할 도서관
     */
    public MainPanel(Library library)
    {
        this.setLayout(null);

        JLabel menuLabel=new JLabel("메뉴");
        menuLabel.setBounds(10, 10, 40, 30);
        this.add(menuLabel);

        menuCombo=new JComboBox<String>(menus);
        menuCombo.setBounds(60, 10, 200, 30);
        menuCombo.addActionListener(this);
        this.add(menuCombo);

        // 기능 패널 6개
        panels=new JPanel[6];
        panels[0]=new BorrowerPanel(library);     // 이용자 등록
        panels[1]=new BookPanel(library);         // 도서 등록
        panels[2]=new LoanPanel(library);         // 도서 대출
        panels[3]=new ReturnPanel(library);       // 도서 반납
        panels[4]=new AvailablePanel(library);    // 대출 가능 목록
        panels[5]=new LoanedPanel(library);       // 대출 중 목록

        // 6개 패널을 메뉴 아래 같은 자리에 겹쳐 두고, 처음에는 첫 번째 패널만 보이게.
        for (int i=0; i<panels.length;i++) {
            panels[i].setBounds(0,50,500,370);
            panels[i].setVisible(i==0);
            this.add(panels[i]);
        }
    }

    /**
     * 메뉴 콤보박스에서 항목을 고르면 호출. 고른 메뉴의 패널만 보이게 함.
     *
     * @param  e  콤보박스 선택 이벤트
     */
    public void actionPerformed(ActionEvent e)
    {
        int index=menuCombo.getSelectedIndex();   // 고른 메뉴의 번호
        for (int i=0; i<panels.length;i++) {
            panels[i].setVisible(i==index);       // 고른 패널만 true, 나머지는 false
        }
    }
}