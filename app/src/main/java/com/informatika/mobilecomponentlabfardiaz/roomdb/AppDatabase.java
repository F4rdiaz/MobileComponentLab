package com.informatika.mobilecomponentlabfardiaz.roomdb;
import androidx.room.Database;
import androidx.room.RoomDatabase;
public class AppDatabase extends RoomDatabase {
    public abstract NoteDao noteDao();
}
