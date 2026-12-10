package coreEngine;

import java.util.TreeSet;
import java.util.Comparator;

/**
 * 책 데이터베이스 클래스 (TreeSet으로 구현)
 *
 * @author (2023320040 이기웅)
 * @version (2026.12.10)
 */
public class BookDB
{
    private TreeSet<Book> bookSet = new TreeSet<Book>(Comparator.comparingInt(book -> Integer.parseInt(book.bookID)));

    /**
     * 책 등록번호 검색 메소드
     *
     * @param  bookID  도서 등록번호
     * @return    검색된 도서 객체 (없으면 null)
     */
    public Book search(String bookID)
    {
        for (Book book : bookSet) {
            if (book.bookID.equals(bookID)) {
                return book;
            }
        }

        return null;
    }

    /**
     * 책 등록번호 검사 메소드
     *
     * @param  bookID  도서 등록번호
     * @return    등록 여부 (true: 등록됨, false: 미등록)
     */
    public boolean check(String bookID)
    {
        return search(bookID) != null;
    }

    /**
     * 책 객체 저장 메소드
     *
     * @param  book  저장할 책 객체
     */
    public void save(Book book)
    {
        bookSet.add(book);
    }

}