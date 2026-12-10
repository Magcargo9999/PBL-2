package FrontGUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import coreEngine.*;
/**
 * 작업 선택 메뉴, 입력칸, 실행/클리어 버튼, 결과 표시를해주는 패널 클래스
 * 작업 선택 메뉴와 버튼의 Action 이벤트를 직접 처리하는 리스너를 겸한다.
 *
 * @author (2025320031 김단이)
 * @version (2026.12.10)
 */
public class MyPanel extends JPanel implements ActionListener
{
    private NewLibMS libMS = new NewLibMS("A시립 도서관");

    private JTextField stIDField = new JTextField(10);
    private JTextField nameField = new JTextField(10);
    private JTextField bookIDField = new JTextField(10);
    private JTextField titleField = new JTextField(10);
    private JTextField authorField = new JTextField(10);

    private String [] menu = {"이용자 등록", "책 등록", "대출", "반납", "대출가능한 책 목록", "대출 중인 책 목록"};
    private JComboBox<String> menuCombo = new JComboBox<String>(menu);

    private JButton runButton = new JButton("실행");
    private JButton clearButton = new JButton("클리어");

    private JTextArea resultArea = new JTextArea();

    /**
     * MyPanel 클래스의 객체 생성자 : 컴포넌트들을 배치하고, 작업 선택 메뉴와 실행 버튼, 클리어 버튼에 리스너를 등록한다.
     * 처음 선택되어 있는 작업에 필요한 입력칸만 입력할 수 있게 한다.
     */
    public MyPanel()
    {
        setLayout(new BorderLayout());

        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new GridLayout(7, 2, 5, 5));

        inputPanel.add(new JLabel("작업 선택"));
        inputPanel.add(menuCombo);
        inputPanel.add(new JLabel("이용자 ID"));
        inputPanel.add(stIDField);
        inputPanel.add(new JLabel("이용자 이름"));
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("책 등록번호"));
        inputPanel.add(bookIDField);
        inputPanel.add(new JLabel("책 제목"));
        inputPanel.add(titleField);
        inputPanel.add(new JLabel("저자 이름"));
        inputPanel.add(authorField);
        inputPanel.add(runButton);
        inputPanel.add(clearButton);

        menuCombo.addActionListener(this);
        runButton.addActionListener(this);
        clearButton.addActionListener(this);

        setInputFields(menuCombo.getSelectedIndex());

        add(inputPanel, BorderLayout.NORTH);
        add(new JScrollPane(resultArea), BorderLayout.CENTER);
    }

    /**
     * 선택한 작업에 필요한 입력칸만 입력할 수 있게 하고, 나머지 입력칸은 비활성화하는 메소드
     *
     * @param  index  작업 선택 메뉴에서 선택된 작업의 번호
     */
    private void setInputFields(int index)
    {
        setField(stIDField, index == 0 || index == 2);
        setField(nameField, index == 0);
        setField(bookIDField, index == 1 || index == 2 || index == 3);
        setField(titleField, index == 1);
        setField(authorField, index == 1);
    }

    /**
     * 입력칸을 활성화하거나 비활성화하는 메소드 : 비활성화된 입력칸은 회색으로 표시한다.
     *
     * @param  field  설정할 입력칸
     * @param  enabled  입력 가능 여부 (true: 입력 가능, false: 입력 불가)
     */
    private void setField(JTextField field, boolean enabled)
    {
        field.setEnabled(enabled);

        if(enabled)
            field.setBackground(Color.WHITE);
        else
            field.setBackground(Color.LIGHT_GRAY);
    }

    /**
     * 작업 선택 메뉴에서 작업을 고르면 입력칸을 지우고 그 작업에 필요한 입력칸만 입력할 수 있게 한다.
     * 실행 버튼이 클릭되면 메뉴에서 선택된 작업을 수행하여 결과를 화면에 출력하고, (책 등록번호는 숫자로 바꿔서 넘긴다)
     * 클리어 버튼이 클릭되면 입력칸과 결과 표시 영역을 모두 지운다.
     *
     * @param  e  작업 선택이나 버튼 클릭으로 생성된 ActionEvent 객체
     */
    public void actionPerformed(ActionEvent e)
    {
        Object source = e.getSource();

        if(source == menuCombo) {
            stIDField.setText("");
            nameField.setText("");
            bookIDField.setText("");
            titleField.setText("");
            authorField.setText("");

            setInputFields(menuCombo.getSelectedIndex());
        }
        else if(source == runButton) {
            String stID = stIDField.getText().trim();
            String name = nameField.getText().trim();
            String bookID = bookIDField.getText().trim();
            String title = titleField.getText().trim();
            String author = authorField.getText().trim();

            int index = menuCombo.getSelectedIndex();
            String result;

            if((index == 1 || index == 2 || index == 3) && !bookID.equals("")) {
                try {
                    bookID = Integer.toString(Integer.parseInt(bookID));
                }
                catch(NumberFormatException ex) {
                    resultArea.append(">>입력 오류 : 책 등록번호는 숫자로 입력하세요.\n");
                    return;
                }
            }

            if(index == 0) {
                if(stID.equals("") || name.equals(""))
                    result = ">>입력 오류 : 이용자 ID와 이용자 이름을 입력하세요.";
                else
                    result = libMS.registerNewBorrower(stID, name);
            }
            else if(index == 1) {
                if(bookID.equals("") || title.equals("") || author.equals(""))
                    result = ">>입력 오류 : 책 등록번호, 책 제목, 저자 이름을 입력하세요.";
                else
                    result = libMS.registerNewBook(bookID, title, author);
            }
            else if(index == 2) {
                if(stID.equals("") || bookID.equals(""))
                    result = ">>입력 오류 : 이용자 ID와 책 등록번호를 입력하세요.";
                else
                    result = libMS.borrowBook(bookID, stID);
            }
            else if(index == 3) {
                if(bookID.equals(""))
                    result = ">>입력 오류 : 책 등록번호를 입력하세요.";
                else
                    result = libMS.returnBook(bookID);
            }
            else if(index == 4) {
                result = libMS.displayBooksForLoan();
            }
            else {
                result = libMS.displayBooksOnLoan();
            }

            resultArea.append(result + "\n");
        }
        else if(source == clearButton) {
            stIDField.setText("");
            nameField.setText("");
            bookIDField.setText("");
            titleField.setText("");
            authorField.setText("");
            resultArea.setText("");
        }
    }
}

