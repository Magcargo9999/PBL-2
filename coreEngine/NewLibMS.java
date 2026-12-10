package coreEngine;
import java.time.LocalDate;
import java.util.TreeSet;

/**
 * 도서관관리시스템 클래스
 *
 * @author (2023320022 편규빈, 2025320070 복창희)
 * @version (2026.12.10)
 */
public class NewLibMS
{
    private String name;
    private BookDB bookDB;
    private UserDB userDB;
    private LoanDB loanDB;
    private ReturnDB returnDB;

    /**
     * NewLibMS 클래스의 객체 생성자 : 도서관 이름을 설정하고 데이터베이스(책DB, 이용자DB, 대출DB, 반납DB)를 생성한다.
     *
     * @param  name  도서관 이름
     */
    public NewLibMS(String name)
    {
        this.name = name;
        bookDB = new BookDB();
        userDB = new UserDB();
        loanDB = new LoanDB();
        returnDB = new ReturnDB();
    }

    /**
     * 책을 빌리는 작업을 수행하는 메소드
     *
     * @param  bookID  도서 등록번호
     * @param  stID  이용자 ID
     * @return    화면에 표시할 대출 결과
     */
    public String borrowBook(String bookID, String stID)
    {
        Book book = bookDB.search(bookID);
        User user = userDB.search(stID);

        String bookInfo;
        String userInfo;

        if (book != null && user != null) {
            bookInfo = book.display();
            userInfo = user.display();
        }
        else {
            return ">>대출 실패 : 책 또는 이용자를 찾을 수 없습니다!";
        }

        boolean resultBook = book.check();
        boolean resultUser = user.check();

        if (resultBook == false && resultUser == true) {
            return ">>대출 실패 : 이미 대출 중인 책입니다.";
        }
        else if (resultBook == true && resultUser == false) {
            return ">>대출 실패 : 이용자가 이미 3권을 대출 중입니다.";
        }
        else if (resultBook == false && resultUser == false) {
            return ">>대출 실패 : 이미 대출 중인 책입니다.";
        }
        else {
            Loan loan = new Loan(user, book);
            String loanInfo = loan.display();
            loanDB.save(bookID, loan);
            return ">>대출 완료 : " + userInfo + " ===> " + bookInfo + " " + loanInfo;
        }
    }

    /**
     * 새 책을 등록하는 메소드
     *
     * @param  bookID  도서 등록번호
     * @param  title  도서 제목
     * @param  author  도서 작가
     * @return    화면에 표시할 등록 결과
     */
    public String registerNewBook(String bookID, String title, String author)
    {
        boolean resultBookID = bookDB.check(bookID);

        if (resultBookID == true) {
            return ">>책 등록 실패 : 이미 등록된 책입니다!";
        }
        else {
            Book book = new Book(bookID, title, author);

            String bookInfo = book.display();

            bookDB.save(book);

            return ">>책 등록 완료 : " + bookInfo;
        }
    }

    /**
     * 새 이용자를 등록하는 메소드
     *
     * @param  stID  이용자 ID
     * @param  name  이용자 이름
     * @return    화면에 표시할 등록 결과
     */
    public String registerNewBorrower(String stID, String name)
    {
        boolean resultStID = userDB.check(stID);

        if (resultStID == true) {
            return ">>이용자 등록 실패 : 이미 등록된 이용자입니다!";
        }
        else {
            User user = new User(stID, name);

            userDB.save(user);

            return ">>이용자 등록 완료 : " + user.display();
        }
    }

    /**
     * 책을 반납하는 작업을 수행하는 메소드 : 반납 기록을 반납DB에 저장하고 대출DB에서 대출 기록을 삭제한다.
     *
     * @param  bookID  도서 등록번호
     * @return    화면에 표시할 반납 결과
     */
    public String returnBook(String bookID)
    {
        Book book = bookDB.search(bookID);

        if (book == null) {
            return ">>반납 실패 : 등록되지 않은 도서입니다.";
        }

        String bookInfo = book.display();

        boolean resultBook = book.check();

        if (resultBook) {
            return ">>반납 실패 : 현재 대출 중인 도서가 아닙니다.";
        }

        Loan loan = loanDB.getLoan(bookID);

        LocalDate returnDate = LocalDate.now();
        boolean resultOverdue = loan.checkOverdue(returnDate);
        LocalDate loanDate = loan.getLoanDate();

        User user = loan.user;
        String stID = user.getStID();

        Return returned = new Return(stID, bookID, loanDate, returnDate, resultOverdue);

        String returnInfo = returned.display();

        returnDB.save(returned);

        book.disconnect(loan);
        user.disconnect(loan);
        loan.disconnect(book);
        loan.disconnect(user);

        loanDB.delete(bookID);

        return ">>반납 완료 : " + bookInfo + " " + returnInfo;
    }

    /**
     * 대출가능한 책의 목록을 등록번호 오름차순으로 만드는 메소드
     *
     * @return    화면에 표시할 대출가능한 책 목록
     */
    public String displayBooksForLoan()
    {
        TreeSet<Book> bookSet = bookDB.getBookSet();

        if (bookSet.size() == 0) {
            return ">>등록된 책이 없습니다.";
        }

        String list = "----- 대출가능한 책 목록 -----";

        for (Book book : bookSet) {
            if (book.check() == true) {
                list = list + "\n" + book.display();
            }
        }

        return list;
    }

    /**
     * 대출 중인 책의 목록을 등록번호 오름차순으로 만드는 메소드
     *
     * @return    화면에 표시할 대출 중인 책 목록
     */
    public String displayBooksOnLoan()
    {
        TreeSet<Book> bookSet = bookDB.getBookSet();

        if (bookSet.size() == 0) {
            return ">>등록된 책이 없습니다.";
        }

        String list = "----- 대출 중인 책 목록 -----";

        for (Book book : bookSet) {
            if (book.check() == false) {
                list = list + "\n" + book.display();
            }
        }

        return list;
    }
}
