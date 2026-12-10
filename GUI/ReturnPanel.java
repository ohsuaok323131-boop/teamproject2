package GUI;

import CoreEngine.Library;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

/**
 * ReturnPanel : 책ID를 입력받아 "반납" 버튼을 누르면 반납을 처리하고, 결과 메세지를 보여준다. 
 *
 * @author (2025320028 오수아, 2025957111 김가희)
 * @version (2026.12.07)
 */
public class ReturnPanel extends JPanel implements ActionListener 
{
    private Library library;
    private JTextField bookIdField;
    private JButton returnButton;
    private JLabel messageLabel;

    /**
     * ReturnPanel 클래스의 객체 생성자. 화면에 보일 컴포넌트를 만들어 패널에 붙인다
     *
     * @param   library  반납을 처리할 도서관
     */
    public ReturnPanel(Library library) {
        this.library = library;
        this.setLayout(null);                       
        this.setBackground(Color.LIGHT_GRAY);

        JLabel title = new JLabel("도서 반납 패널",SwingConstants.CENTER);
        title.setBounds(0, 5, 470, 20);
        this.add(title);

        JLabel bookIdLabel = new JLabel("책 ID");
        bookIdLabel.setBounds(10, 40, 100, 30);
        this.add(bookIdLabel);

        bookIdField = new JTextField(30);
        bookIdField.setBounds(100, 40, 360, 30);
        this.add(bookIdField);

        returnButton = new JButton("반납");
        returnButton.setBounds(10, 120, 100, 50);
        returnButton.setBackground(Color.BLUE);
        returnButton.setOpaque(true);
        returnButton.addActionListener(this);  
        this.add(returnButton);

        messageLabel = new JLabel("");
        messageLabel.setBounds(10, 175, 450, 30);
        this.add(messageLabel);
    }

    /**
     * "반납" 버튼을 누르면 호출된다. 입력한 ID로 반납을 처리하고 결과 메시지를 화면에 띄운다
     *
     * @param  e  버튼 클릭 이벤트
     */
    public void actionPerformed(ActionEvent e) {
        String result = library.returnBook(bookIdField.getText().trim());
        messageLabel.setText(result);          
    }
}