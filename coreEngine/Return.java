package coreEngine;

import java.time.LocalDate;

/**
 * 반납 객체를 생성하는 클래스
 *
 * @author (2023320022 편규빈)
 * @version (2026.12.10)
 */
public class Return
{
    private String stID;
    private String bookID;
    private LocalDate loanDate;
    private LocalDate returnDate;
    private boolean resultOverdue;

    /**
     * Return 클래스의 객체 생성자
     *
     * @param  stID  이용자 ID
     * @param  bookID  도서 등록번호
     * @param  loanDate  대출일
     * @param  returnDate  실제 반납일
     * @param  resultOverdue  연체 여부
     */
    public Return(String stID, String bookID, LocalDate loanDate,
    LocalDate returnDate, boolean resultOverdue)
    {
        this.stID = stID;
        this.bookID = bookID;
        this.loanDate = loanDate;
        this.returnDate = returnDate;
        this.resultOverdue = resultOverdue;
    }

    /**
     * 반납 객체의 정보를 화면에 출력할 문자열로 만드는 메소드
     *
     * @return    대출일, 반납일, 연체 여부
     */
    public String display()
    {
        String overdue;
        if (resultOverdue) {
            overdue = "연체";
        }
        else {
            overdue = "정상";
        }
        return "(대출일 : " + loanDate + ", 반납일 : " + returnDate + ", 연체 여부 : " + overdue + ")";
    }
}