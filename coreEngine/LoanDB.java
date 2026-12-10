package coreEngine;

import java.util.HashMap;

/**
 * 대출 데이터베이스 클래스 (HashMap으로 구현)
 *
 * @author (2023320040 이기웅, 2023320022 편규빈)
 * @version (2026.12.10)
 */
public class LoanDB
{
    private HashMap<String, Loan> loanMap = new HashMap<String, Loan>();

    /**
     * 대출 객체 저장 메소드
     *
     * @param  bookID  도서 등록번호
     * @param  loan  대출 객체
     */
    public void save(String bookID, Loan loan)
    {
        loanMap.put(bookID, loan);
    }

    /**
     * 도서 등록번호를 이용한 Loan 객체 검색 메소드
     *
     * @param  bookID  도서 등록번호
     * @return    Loan 대출 객체 (없으면 null)
     */
    public Loan getLoan(String bookID)
    {
        return loanMap.get(bookID);
    }

     /**
     * Loan 객체 삭제 메소드
     *
     * @param  bookID  삭제할 대출 객체의 도서 등록번호
     */
    public void delete(String bookID)
    {
        loanMap.remove(bookID);
    }
}

