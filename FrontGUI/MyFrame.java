package FrontGUI;

import javax.swing.*;
import java.awt.*;
/**
 * 도서관관리시스템(NewLibMS)의 화면을 구성하는 프레임 클래스
 *
 * @author (2025320031 김단이)
 * @version (2026.12.10)
 */
public class MyFrame extends JFrame
{
    /**
     * MyFrame 클래스의 객체 생성자 : 입력과 결과 표시를 담당하는 패널을 붙이고 프레임을 출력한다.
     */
    public MyFrame()
    {
        setTitle("NewLibMS");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Container c = getContentPane();

        c.add(new MyPanel(), BorderLayout.CENTER);

        setSize(500, 550);
        setVisible(true);
    }
}
