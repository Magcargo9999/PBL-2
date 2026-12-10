package coreEngine;

import java.time.LocalDate;

/**
 * 대출 객체를 생성하는 클래스
 *
 * @author (2023320040 이기웅)
 * @version (2026.12.10)
 */
public class Loan
{
    private LocalDate loanDate;
    private LocalDate returnDue;
    User user;
    private Book book;

    /**
     * Loan 클래스의 객체 생성자 : 이용자, 책과 연결하고 대출일과 반납기한(대출일로부터 14일)을 설정한다.
     *
     * @param  user  대출 이용자
     * @param  book  대출 도서
     */
    public Loan(User user, Book book)
    {
        this.user = user;
        this.book = book;

        user.loanList.add(this);
        book.loan = this;

        this.loanDate = LocalDate.now();
        this.returnDue = loanDate.plusDays(14);
    }

    /**
     * 대출 객체의 정보를 화면에 출력할 문자열로 만드는 메소드
     *
     * @return    대출일과 반납기한
     */
    public String display()
    {
        return "(대출일 : " + loanDate + ", 반납기한 : " + returnDue + ")";
    }
    
      /**
     * 반납일을 기준으로 연체 여부를 검사하는 메소드
     *
     * @param  returnDate  실제 반납일
     * @return    연체 여부 (true: 연체, false: 정상 반납)
     */
    public boolean checkOverdue(LocalDate returnDate)
    {
        return returnDate.isAfter(returnDue);
    }

    /**
     * 대출일을 반환하는 메소드
     *
     * @return    대출일
     */
    public LocalDate getLoanDate()
    {
        return loanDate;
    }

    /**
     * 대출 도서와의 연결을 해제하는 메소드
     *
     * @param  book  연결을 해제할 도서 객체
     */
    public void disconnect(Book book)
    {
        if (this.book == book) {
            this.book = null;
        }
    }

    /**
     * 대출 이용자와의 연결을 해제하는 메소드
     *
     * @param  user  연결을 해제할 이용자 객체
     */
    public void disconnect(User user)
    {
        if (this.user == user) {
            this.user = null;
        }
    }
}





