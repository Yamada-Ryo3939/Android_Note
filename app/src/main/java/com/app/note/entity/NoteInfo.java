package com.app.note.entity;


import java.io.Serializable;

/**
 *         db.execSQL("create table note_table(note_id integer primary key autoincrement," +
 *                 "username text," +
 *                 "note_title text," +
 *                 "note_content text," +
 *                 "note_create_time text," +
 *                 "note_is_top integer " +
 *                 ")");
 */
public class NoteInfo implements Serializable {
    private int note_id;
    private String username;
    private String note_title;
    private String note_content;
    private String note_create_time;

    public NoteInfo(int note_id, String username, String not_title, String note_content, String note_create_time, int note_is_top) {
        this.note_id = note_id;
        this.username = username;
        this.note_title = not_title;
        this.note_content = note_content;
        this.note_create_time = note_create_time;
        this.note_is_top = note_is_top;

    }

    public int getNote_is_top() {
        return note_is_top;
    }

    public void setNote_is_top(int note_is_top) {
        this.note_is_top = note_is_top;
    }

    public int getNote_id() {
        return note_id;
    }

    public void setNote_id(int note_id) {
        this.note_id = note_id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getNote_title() {
        return note_title;
    }

    public void setNote_title(String note_title) {
        this.note_title = note_title;
    }

    public String getNote_content() {
        return note_content;
    }

    public void setNote_content(String note_content) {
        this.note_content = note_content;
    }

    public String getNote_create_time() {
        return note_create_time;
    }

    public void setNote_create_time(String note_create_time) {
        this.note_create_time = note_create_time;
    }

    private int note_is_top;



}
