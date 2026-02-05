package com.example.sqliteintro;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;

public class MyOpenHelper extends SQLiteOpenHelper {
    public static final String DATABASE_NAME = "comments.db";
    public static final int DATABASE_VERSION = 1;

    public static final String TABLE_COMMENTS = "comments";
    public static final String COL_ID = "id";
    public static final String COL_NAME = "name";
    public static final String COL_TEXT = "text";

    public MyOpenHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        String CREATE_TABLE = "CREATE TABLE " + TABLE_COMMENTS + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_NAME + " TEXT, " +
                COL_TEXT + " TEXT" +
                ")";

        db.execSQL(CREATE_TABLE);
    }
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_COMMENTS);
        onCreate(db);
    }

    public void insertComment(String name, String text) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(COL_NAME, name);
        values.put(COL_TEXT, text);

        db.insert(TABLE_COMMENTS, null, values);
        db.close();
    }

    public ArrayList<Comment> getAllComments() {
        ArrayList<Comment> comments = new ArrayList<>();

        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT * FROM " + TABLE_COMMENTS,
                null
        );

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(COL_ID));
                String name = cursor.getString(cursor.getColumnIndexOrThrow(COL_NAME));
                String text = cursor.getString(cursor.getColumnIndexOrThrow(COL_TEXT));

                Comment comment = new Comment(id, name, text);
                comments.add(comment);

            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();

        return comments;
    }

    public void deleteComment(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(
                TABLE_COMMENTS,
                COL_ID + "=?",
                new String[]{String.valueOf(id)}
        );
        db.close();
    }
}
