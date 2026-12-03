package diaryPackage;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DiaryTest {


    private Diary diary;
    @BeforeEach

      public void setUp(){
        String userName= "mike";

        diary = new Diary(userName,"1234");
    }

    @Test
    public void newDiaryShouldBeLocked() {
        assertTrue(diary.isLocked());
    }

   @Test
    public void testToUnlockDiary (){


        diary.unlockDiary("1234");

        assertFalse(diary.isLocked());


    }

    @Test
    public void testToLockDiary(){
        diary.unlockDiary("1234");
        diary.lockDiary();
        assertTrue(diary.isLocked());

    }

    @Test
    public void wrongPasswordShouldNotUnlockDiary() {
        diary.unlockDiary("1111");

        assertTrue(diary.isLocked());
    }

    @Test
    public void testTocheckifEntryIsCreated(){
            diary.unlockDiary("1234");
            diary.createEntry("reading","reading dietel ");
            assertEquals(1,diary.getEntrySize());
    }

    @Test
    public void testShouldThrowExceptionWhenTitleisBlankOrWhenBodyIsEmpty(){
        diary.unlockDiary("1234");
        assertThrows(IllegalArgumentException.class,()->diary.createEntry("","i am awake"));
        assertThrows(IllegalArgumentException.class,()->diary.createEntry("read",""));

    }

    @Test
    public void testThatYouCanFindEntryById(){
        diary.unlockDiary("1234");
        diary.createEntry("read","reading dietel");
        diary.createEntry("fight","boxing");

        Entry firstEntry= diary.findEntryById(1);
        Entry secondEntry = diary.findEntryById(2);

        assertEquals("read",firstEntry.getTitle());
        assertEquals("boxing",secondEntry.getBody());
    }



    @Test
    public void findingAnEntryThatDoesNotExistShouldThrowException() {
        diary.unlockDiary("1234");
        diary.createEntry("Read", "Book");

        assertThrows(IllegalArgumentException.class, () -> diary.findEntryById(2));
    }

    @Test
    public void testThatYouCanUpdateEntry(){

        diary.unlockDiary("1234");
        diary.createEntry("read","reading dietel");
        diary.createEntry("fight","boxing");

        Entry firstEntry= diary.findEntryById(1);
        Entry secondEntry = diary.findEntryById(2);

        diary.updateEntry(2,"sleep","sleeping");

        assertEquals("sleep",secondEntry.getTitle());

    }


}
