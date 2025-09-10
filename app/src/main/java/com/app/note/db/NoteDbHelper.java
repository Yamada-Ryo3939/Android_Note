package com.app.note.db;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import com.app.note.entity.NoteInfo;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class NoteDbHelper extends SQLiteOpenHelper {
    private static NoteDbHelper sHelper;
    private static final String DB_NAME = "note.db";
    private static final int VERSION = 1;

    public NoteDbHelper(@Nullable Context context, @Nullable String name, @Nullable SQLiteDatabase.CursorFactory factory, int version) {
        super(context, name, factory, version);
    }

    // 创建单例，供使用调用该类里面的增删改查的方法
    public synchronized static NoteDbHelper getInstance(Context context) {
        if (null == sHelper) {
            sHelper = new NoteDbHelper(context, DB_NAME, null, VERSION);
        }
        return sHelper;
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // 建表
        db.execSQL("create table note_table(note_id integer primary key autoincrement," +
                "username text," +
                "note_title text," +
                "note_content text," +
                "note_create_time text," +
                "note_is_top integer " +
                ")");

    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {

    }

    /**
     * 创建备忘录
     */
    public int createNote(String username, String note_title, String note_content) {
        // 获取 SQLiteDatabase 实例
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        // 填充占位符
        values.put("username", username);
        values.put("note_title", note_title);
        values.put("note_content", note_content);
        values.put("note_create_time", getCurrentTime());
        values.put("note_is_top", 0);
        // 执行
        long insert = db.insert("note_table", null, values);
//        db.close(); // 关闭数据库连接
        return (int) insert;
    }

    /**
     * 获取当前时间的字符串表示
     */
    private String getCurrentTime() {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        return dateFormat.format(new Date());
    }

    /**
     * 查询备忘录
     */
    @SuppressLint("Range")
    public List<NoteInfo> queryNoteListData(String username) {
        SQLiteDatabase db = getReadableDatabase();
        List<NoteInfo> noteInfoList = new ArrayList<>();
        String sql = "SELECT note_id, username, note_title, note_content, note_create_time, note_is_top " +
                "FROM note_table " +
                "WHERE username = ? " +
                "ORDER BY note_is_top DESC, note_create_time DESC"; // 置顶的笔记排在前面，并按创建时间倒序
        String[] selectionArgs = {username};
        Cursor cursor = db.rawQuery(sql, selectionArgs);
        try {
            while (cursor.moveToNext()) {
                int note_id = cursor.getInt(cursor.getColumnIndex("note_id"));
                String userName = cursor.getString(cursor.getColumnIndex("username"));
                String note_title = cursor.getString(cursor.getColumnIndex("note_title"));
                String note_content = cursor.getString(cursor.getColumnIndex("note_content"));
                String note_create_time = cursor.getString(cursor.getColumnIndex("note_create_time"));
                int note_is_top = cursor.getInt(cursor.getColumnIndex("note_is_top"));
                noteInfoList.add(new NoteInfo(note_id, userName, note_title, note_content, note_create_time, note_is_top));
            }
        } finally {
//            cursor.close();
        }
        return noteInfoList;
    }

    /**
     * 更新备忘录
     */
    /**
     * 更新备忘录
     */
    public int updateNote(int note_id, String note_title, String note_content) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("note_title", note_title);
        values.put("note_content", note_content);
        // 执行更新操作
        int rowsAffected = db.update("note_table", values, "note_id = ?", new String[]{String.valueOf(note_id)});
        // db.close(); // 关闭数据库连接
        return rowsAffected > 0 ? 1 : 0;
    }

    /**
     * 删除备忘录
     */
    public int deleteNote(int note_id) {
        SQLiteDatabase db = getWritableDatabase();
        // 执行删除操作
        int rowsAffected = db.delete("note_table", "note_id = ?", new String[]{String.valueOf(note_id)});
        // db.close(); // 关闭数据库连接
        return rowsAffected > 0 ? 1 : 0;
    }

    public List<NoteInfo> searchNote(String content) {
        SQLiteDatabase db = getReadableDatabase();
        List<NoteInfo> noteInfoList = new ArrayList<>();
        // 使用 LIKE 和通配符 % 实现模糊搜索
        String sql = "SELECT note_id, username, note_title, note_content, note_create_time, note_is_top " +
                "FROM note_table " +
                "WHERE note_content LIKE ?";
        // 构造模糊查询参数（前后添加通配符）
        String[] selectionArgs = new String[]{"%" + content + "%"};

        Cursor cursor = db.rawQuery(sql, selectionArgs);
        try {
            while (cursor.moveToNext()) {
                @SuppressLint("Range") int note_id = cursor.getInt(cursor.getColumnIndex("note_id"));
                @SuppressLint("Range") String username = cursor.getString(cursor.getColumnIndex("username"));
                @SuppressLint("Range") String note_title = cursor.getString(cursor.getColumnIndex("note_title"));
                @SuppressLint("Range") String note_content = cursor.getString(cursor.getColumnIndex("note_content"));
                @SuppressLint("Range") String note_create_time = cursor.getString(cursor.getColumnIndex("note_create_time"));
                @SuppressLint("Range") int note_is_top = cursor.getInt(cursor.getColumnIndex("note_is_top"));

                noteInfoList.add(new NoteInfo(
                        note_id,
                        username,
                        note_title,
                        note_content,
                        note_create_time,
                        note_is_top
                ));
            }
        } finally {
            cursor.close(); // 确保 Cursor 被关闭
        }
        return noteInfoList;
    }

    public int updateNoteTop(int note_id, int isTop) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("note_is_top", isTop);
        int rowsAffected = db.update("note_table", values, "note_id = ?", new String[]{String.valueOf(note_id)});
        return rowsAffected;
    }

    /**
     * 编辑笔记内容
     */
    public int editNote(int note_id, String note_content) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("note_content", note_content);
        // 执行更新操作
        int rowsAffected = db.update("note_table", values, "note_id = ?", new String[]{String.valueOf(note_id)});
        // db.close(); // 关闭数据库连接
        return rowsAffected > 0 ? 1 : 0;
    }
}