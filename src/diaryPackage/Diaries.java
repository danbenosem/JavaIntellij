package diaryPackage;

import java.util.ArrayList;

public class Diaries {

    private ArrayList<Diary> diaries;


    public Diaries() {
        diaries = new ArrayList<>();
    }



    public void addDiary(String username, String password) {

            Diary diary = new Diary(username, password);
            diaries.add(diary);

    }

    public Diary findUser(String userName) {
        for (Diary diary : diaries) {
            if (diary.getUserName().equals(userName)) {
                return diary;
            }
        }
        throw new IllegalArgumentException("User not found");
    }

    public int getDiariesSize(){
        return diaries.size();
    }
    public void delete(String userName, String password) {

        for (int index = 0; index < diaries.size(); index++) {

            Diary diary = diaries.get(index);
            boolean isValidName= (diary.getUserName().equals(userName));
            boolean isValidPassword =  diary.verifyPassword(password);

            if (isValidName &&isValidPassword )  {

                diaries.remove(index);
                return;
            }
        }

        throw new IllegalArgumentException("Invalid username or password");
    }
}
