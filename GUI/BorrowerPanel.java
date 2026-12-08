package GUI;

import CoreEngine.Library;
import CoreEngine.Borrower;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

/**
 * BorrowerPanel : 이용자 ID와 이름을 입력받아 "등록" 버튼을 누르면 신규 이용자를 등록하고, 결과 메시지와 등록된 이용자 목록을 보여준다.
 *
 * @author (2025320012 박현서, 2025957111 김가희)
 * @version (2026.12.08)
 */
public class BorrowerPanel extends JPanel implements ActionListener
{
    private Library library;
    private JTextField idField;
    private JTextField nameField;
    private JButton registerButton;
    private JLabel messageLabel;
    private JTextArea listArea;

    /**
     * BorrowerPanel 클래스의 객체 생성자. 화면에 보일 컴포넌트를 만들어 패널에 붙인다
     *
     * @param  library  이용자를 등록할 도서관
     */
    public BorrowerPanel(Library library){
        this.library = library;
        this.setLayout(null);
        this.setBackground(Color.LIGHT_GRAY);

        JLabel title = new JLabel("이용자 등록 패널", SwingConstants.CENTER);
        title.setBounds(0, 5, 470, 20);
        this.add(title);

        JLabel idLabel = new JLabel("이용자 ID");
        idLabel.setBounds(10, 40, 100, 30);
        this.add(idLabel);

        idField = new JTextField(30);
        idField.setBounds(100, 40, 360, 30);
        this.add(idField);

        JLabel nameLabel = new JLabel("이름");
        nameLabel.setBounds(10, 80, 100, 30);
        this.add(nameLabel);

        nameField = new JTextField(30);
        nameField.setBounds(100, 80, 360, 30);
        this.add(nameField);
        
        registerButton = new JButton("등록");
        registerButton.setBounds(10, 120, 100, 50);
        registerButton.setBackground(Color.BLUE);
        registerButton.setOpaque(true);
        registerButton.addActionListener(this);
        this.add(registerButton);

        messageLabel = new JLabel("");
        messageLabel.setBounds(10, 175, 450, 30);
        this.add(messageLabel);

        listArea = new JTextArea();
        listArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(listArea);
        scrollPane.setBounds(10, 210, 450, 140);
        this.add(scrollPane);
    }
    
    /**
     * "등록" 버튼을 누르면 호출된다. 입력한 ID와 이름으로 이용자를 등록하고 결과 메시지를 화면에 띄운다
     *
     * @param   e  버튼 클릭 이벤트
     */
    public void actionPerformed(ActionEvent e) {
        String id = idField.getText().trim();
        String name = nameField.getText().trim();

        if (id.length() == 0 || name.length() == 0) {
            messageLabel.setText("이용자 ID와 이름을 모두 입력하세요.");
            return;
        }

        if (library.addBorrower(new Borrower(id, name))) {
            messageLabel.setText(name + "님이 등록되었습니다.");
            listArea.append(id + "   " + name + "\n");
            idField.setText("");
            nameField.setText("");
        } else {
            messageLabel.setText("이미 등록된 이용자 ID입니다.");
        }
    }
}