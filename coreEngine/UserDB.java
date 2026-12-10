package coreEngine;

import java.util.HashMap;

/**
 * 이용자 데이터베이스 클래스 (HashMap으로 구현)
 *
 * @author (2023320040 이기웅)
 * @version (2026.12.10)
 */
public class UserDB
{
    private HashMap<String, User> userMap = new HashMap<String, User>();

    /**
     * 이용자 ID 검색 메소드
     *
     * @param  stID  이용자 ID
     * @return    검색된 이용자 객체 (없으면 null)
     */
    public User search(String stID)
    {
        return userMap.get(stID);
    }

    /**
     * 이용자 ID 검사 메소드
     *
     * @param  stID  이용자 ID
     * @return    등록 여부 (true: 등록됨, false: 미등록)
     */
    public boolean check(String stID)
    {
        return search(stID) != null;
    }

    /**
     * 이용자 객체 저장 메소드
     *
     * @param  user  저장할 이용자 객체
     */
    public void save(User user)
    {
        userMap.put(user.stID, user);
    }
}