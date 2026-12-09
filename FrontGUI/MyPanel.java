package FrontGUI;

/**
 * 작업 선택 메뉴, 입력칸, 실행/클리어 버튼, 결과 표시를해주는 패널 클래스
 * 작업 선택 메뉴와 버튼의 Action 이벤트를 직접 처리하는 리스너를 겸한다.
 *
 * @author (2023320022 편규빈)
 * @version (2026.12.09)
 */
public class MyPanel
{
    // 인스턴스 변수 - 다음의 예제를 사용자에 맞게 변경하세요.
    private int x;

    /**
     * MyPanel 클래스의 객체 생성자
     */
    public MyPanel()
    {
        // 인스턴스 변수 초기화
        x = 0;
    }

    /**
     * 예제 메소드 - 이 주석을 사용자에 맞게 바꾸십시오
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 더하기 y의 결과값을 반환
     */
    public int sampleMethod(int y)
    {
        // 여기에 코드를 작성하세요.
        return x + y;
    }
}
