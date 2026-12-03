package diaryPackage;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class DiariesTest {

    @Test

    public void testThatDiaryCanBeAdded(){
     Diaries diaries= new Diaries();
     diaries.addDiary("dan","1235");

     assertEquals(1,diaries.getDiariesSize());

    }


    @Test

    public void testThatYouCanFindDiaryByUserName(){
        Diaries diaries= new Diaries();
        diaries.addDiary("dan","1235");
        diaries.addDiary("kan","1235");

      Diary diary=  diaries.findUser("kan");

      assertEquals("kan",diary.getUserName());



    }

    @Test
    public void findingUnknownUserShouldThrowException() {
        Diaries diaries = new Diaries();

        diaries.addDiary("dan", "1235");

        assertThrows(IllegalArgumentException.class, () -> diaries.findUser("mike"));

    }


    @Test
    public void testThatDiaryCanBeDeleted() {
        Diaries diaries = new Diaries();

        diaries.addDiary("dan", "1234");
        diaries.addDiary("kan", "5678");

        diaries.delete("kan", "5678");

        assertThrows(IllegalArgumentException.class, () -> diaries.findUser("kan"));
        assertEquals("dan", diaries.findUser("dan").getUserName());
    }

}
