package GUI;
import CoreEngine.Library;
import CoreEngine.Book;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;

/**
 * AvailablePanel: "목록 보기" 버튼을 누르면 대출 가능한 책을 책 ID 오름차순으로 보여줌.
 *
 * @author (2025957111 김가희)
 * @version (2026.12.08)
 */
public class AvailablePanel extends JPanel implements ActionListener
{
    private Library library;
    private JButton showButton;
    private JTextArea listArea;

    /**
     * AvailablePanel 클래스의 객체 생성자. 화면에 보일 컴포넌트를 만들어 패널에 붙임.
     *
     * @param  library  목록을 가져올 도서관
     */
    public AvailablePanel(Library library)
    {
        this.library=library;
        this.setLayout(null);
        this.setBackground(Color.LIGHT_GRAY);

        JLabel title=new JLabel("대출 가능 목록 패널",SwingConstants.CENTER);
        title.setBounds(0,5,470,20);
        this.add(title);

        showButton=new JButton("목록 보기");
        showButton.setBounds(10,40,100,50);
        showButton.setBackground(Color.BLUE);
        showButton.setOpaque(true);
        showButton.addActionListener(this);
        this.add(showButton);

        listArea=new JTextArea();
        listArea.setEditable(false);                // 목록은 읽기 전용
        JScrollPane scrollPane=new JScrollPane(listArea);
        scrollPane.setBounds(10,100,450,250);
        this.add(scrollPane);
    }
    
    /**
     * "목록 보기" 버튼을 누르면 호출됨. 대출 가능한 책을 ID 오름차순으로 listArea에 보여줌.
     *
     * @param  e  버튼 클릭 이벤트
     */
    public void actionPerformed(ActionEvent e)
    {
        listArea.setText("");
        ArrayList<Book> books=library.getAvailableBooks();

        if (books.size()==0) {
            listArea.append("대출 가능한 책이 없습니다.\n");
            return;
        }

        for (int i=0; i<books.size();i++) {
            Book b=books.get(i);
            listArea.append(b.getId()+"   " +b.getTitle()+"   "+b.getAuthor()+"\n");
        }
        listArea.append("\n총 "+books.size()+"권");
    }
}