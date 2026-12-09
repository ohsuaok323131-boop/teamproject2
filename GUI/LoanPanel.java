package GUI;

import CoreEngine.Library;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

/**
 * LoanPanel : 이용자ID와 책ID를 입력받아 "대출" 버튼을 누르면 대출을 처리하고, 결과 메세지를 보여준다. 
 *
 * @author (2025320028오수아, 2025957111 김가희)
 * @version (2026.12.07)
 */
public class LoanPanel extends JPanel implements ActionListener
{
    private Library library;
    private JTextField userIdField;
    private JTextField bookIdField;
    private JButton loanButton;
    private JLabel messageLabel;

    /**
     * LoanPanel 클래스의 객체 생성자. 화면에 보일 컴포넌트를 만들어 패널에 붙인다
     *
     * @param  library  대출을 처리할 도서관
     */
    public LoanPanel(Library library){
        this.library = library;
        this.setLayout(null);
        this.setBackground(Color.LIGHT_GRAY);

        JLabel title = new JLabel("도서 대출 패널", SwingConstants.CENTER);
        title.setBounds(0, 5, 470, 20);
        this.add(title);

        JLabel userIdLabel = new JLabel("이용자 ID");
        userIdLabel.setBounds(10, 40, 100, 30);
        this.add(userIdLabel);

        userIdField = new JTextField(30);
        userIdField.setBounds(100, 40, 360, 30);
        this.add(userIdField);

        JLabel bookIdLabel = new JLabel("책 ID");
        bookIdLabel.setBounds(10, 80, 100, 30);
        this.add(bookIdLabel);

        bookIdField = new JTextField(30);
        bookIdField.setBounds(100, 80, 360, 30);
        this.add(bookIdField);

        loanButton = new JButton("대출");
        loanButton.setBounds(10, 120, 100, 50);
        loanButton.setBackground(Color.BLUE);
        loanButton.setOpaque(true);
        loanButton.addActionListener(this);    
        this.add(loanButton);

        messageLabel = new JLabel("");
        messageLabel.setBounds(10, 175, 450, 30);
        this.add(messageLabel);
    }

    /**
     * "대출" 버튼을 누르면 호출된다. 입력한 ID로 대출을 처리하고 결과 메시지를 화면에 띄운다
     *
     * @param   e  버튼 클릭 이벤트
     */
    public void actionPerformed(ActionEvent e) {
        String result=library.borrowBook(userIdField.getText().trim(),bookIdField.getText().trim());
        messageLabel.setText(result);         
    }
}