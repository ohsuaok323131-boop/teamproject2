package GUI;

import CoreEngine.Library;
import CoreEngine.Book;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

/**
 * BookPanel : 도서 ID, 제목, 저자를 입력받아 "등록" 버튼을 누르면 신규 서적을 등록하고, 결과 메시지와 등록된 책 목록을 보여준다.
 *
 * @author (2025320012 박현서, 2025957111 김가희)
 * @version (2026.12.08)
 */
public class BookPanel extends JPanel implements ActionListener
{
    private Library library;
    private JTextField idField;
    private JTextField titleField;
    private JTextField authorField;
    private JButton registerButton;
    private JLabel messageLabel;
    private JTextArea listArea;

    /**
     * BookPanel 클래스의 객체 생성자. 화면에 보일 컴포넌트를 만들어 패널에 붙인다
     *
     * @param  library  책을 등록할 도서관
     */
    public BookPanel(Library library){
        this.library = library;
        this.setLayout(null);
        this.setBackground(Color.LIGHT_GRAY);

        JLabel title = new JLabel("도서 등록 패널", SwingConstants.CENTER);
        title.setBounds(0, 5, 470, 20);
        this.add(title);

        JLabel idLabel = new JLabel("도서 ID");
        idLabel.setBounds(10, 40, 100, 30);
        this.add(idLabel);

        idField = new JTextField(30);
        idField.setBounds(100, 40, 360, 30);
        this.add(idField);

        JLabel titleLabel = new JLabel("제목");
        titleLabel.setBounds(10, 80, 100, 30);
        this.add(titleLabel);

        titleField = new JTextField(30);
        titleField.setBounds(100, 80, 360, 30);
        this.add(titleField);
        
        JLabel authorLabel = new JLabel("저자");
        authorLabel.setBounds(10, 120, 100, 30);
        this.add(authorLabel);

        authorField = new JTextField(30);
        authorField.setBounds(100, 120, 360, 30);
        this.add(authorField);

        registerButton = new JButton("등록");
        registerButton.setBounds(10, 160, 100, 50);
        registerButton.setBackground(Color.BLUE);
        registerButton.setOpaque(true);
        registerButton.addActionListener(this);
        this.add(registerButton);

        messageLabel = new JLabel("도서 ID는 B01 ~ B99 형식으로 입력하세요.");
        messageLabel.setBounds(10, 215, 450, 30);
        this.add(messageLabel);

        listArea = new JTextArea();
        listArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(listArea);
        scrollPane.setBounds(10, 250, 450, 100);
        this.add(scrollPane);
    }
    
    /**
     * "등록" 버튼을 누르면 호출된다. 입력한 정보로 책을 등록하고 결과 메시지를 화면에 띄운다
     *
     * @param   e  버튼 클릭 이벤트
     */
    public void actionPerformed(ActionEvent e) {
        String id = idField.getText().trim();
        String bookTitle = titleField.getText().trim();
        String author = authorField.getText().trim();

        if (id.length() == 0 || bookTitle.length() == 0 || author.length() == 0) {
            messageLabel.setText("도서 ID, 제목, 저자를 모두 입력하세요.");
            return;
        }

        if (!isValidId(id)) {
            messageLabel.setText("도서 ID는 B01 ~ B99 형식으로 입력하세요.");
            return;
        }

        if (library.addBook(new Book(id, bookTitle, author))) {
            messageLabel.setText("'" + bookTitle + "' 책이 등록되었습니다.");
            listArea.append(id + "   " + bookTitle + "   " + author + "\n");
            idField.setText("");
            titleField.setText("");
            authorField.setText("");
        } else {
            messageLabel.setText("이미 등록된 도서 ID입니다.");
        }
    }
    
    /**
     * 도서 ID가 B01 ~ B99 형식인지 확인한다.
     *
     * @param   id  확인할 도서 ID
     * @return  형식에 맞으면 true, 아니면 false
     */
    private boolean isValidId(String id) {
        if (id.length() != 3) {
            return false;
        }
        if (id.charAt(0) != 'B') {
            return false;
        }
        if (!Character.isDigit(id.charAt(1)) || !Character.isDigit(id.charAt(2))) {
            return false;
        }
        return !id.equals("B00");
    }
}