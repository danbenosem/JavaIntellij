package diaryPackage;

import java.util.ArrayList;

public class Diary {

    private String userName;
    private String password;
    private boolean isLocked=true;
    private ArrayList<Entry>entries;
    private int count =0;

    public Diary(String userName, String password){
      this.userName= userName;
      this.password= password;
      this.entries= new ArrayList<>();

    }


    public boolean isLocked(){

        return isLocked;
    }


    public void unlockDiary(String pin) {
        boolean isValid= (pin.equals(password));
        if(isValid){
            isLocked=false;
        }
    }


    public void lockDiary() {
        isLocked=true;
    }

    public void createEntry(String title, String body) {

        if (title == null || title.isBlank()) throw new IllegalArgumentException("Title cannot be null or blank");

        if (body == null || body.isBlank()) throw new IllegalArgumentException("Body cannot be null or blank");

        Entry entry = new Entry(++count,title,body);
        entries.add(entry);

    }


    public Entry findEntryById(int id){

        for(Entry entry:entries){
            if(id==entry.getId()){
                return entry;
            }
        }
         throw new IllegalArgumentException("invalid id");

    }



    public int getEntrySize(){
        return entries.size();
    }

    public void updateEntry(int id, String title, String body) {
          Entry entry = findEntryById(id);
          entry.updateEntry(title,body);


    }

    public String getUserName(){
        return userName;
    }


    public boolean verifyPassword(String password) {
        return this.password.equals(password);
    }
}
