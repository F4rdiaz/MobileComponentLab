package com.informatika.mobilecomponentlabfardiaz.roomdb;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

public class Note {
    @PrimaryKey(autoGenerate = true)
    public int id;
    public String text;
}
