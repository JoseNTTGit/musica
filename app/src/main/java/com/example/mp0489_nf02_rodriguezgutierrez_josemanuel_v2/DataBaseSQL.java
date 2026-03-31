package com.example.mp0489_nf02_rodriguezgutierrez_josemanuel_v2;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;

public class DataBaseSQL extends SQLiteOpenHelper {

    private static final String DB_NAME = "audio";
    private static final int DB_VERSION = 1;

    public DataBaseSQL(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE media (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "titulo TEXT NOT NULL," +
                "url TEXT NOT NULL)");

        db.execSQL("INSERT INTO media (titulo, url) VALUES ('Cancion 1', 'http://www.musicamp3.com/sonido1.mp3')");
        db.execSQL("INSERT INTO media (titulo, url) VALUES ('Cancion 2', 'http://www.musicamp3.com/sonido2.mp3')");
        db.execSQL("INSERT INTO media (titulo, url) VALUES ('Cancion 3', 'http://www.musicamp3.com/sonido3.mp3')");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS media");
        onCreate(db);
    }

    public long insertarAudio(String titulo, String url) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("titulo", titulo);
        values.put("url", url);
        return db.insert("media", null, values);
    }

    public ArrayList<String> getAllAudios() {
        ArrayList<String> audios = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.rawQuery("SELECT id, titulo FROM media ORDER BY id ASC", null);
        if (c.moveToFirst()) {
            do {
                int id = c.getInt(0);
                String titulo = c.getString(1);
                audios.add(id + ". " + titulo);
            } while (c.moveToNext());
        }
        c.close();
        return audios;
    }

    public ArrayList<String> getAudio(int id) {
        ArrayList<String> audio = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.rawQuery("SELECT id, titulo, url FROM media WHERE id = ?", new String[]{String.valueOf(id)});
        if (c.moveToFirst()) {
            audio.add(String.valueOf(c.getInt(0)));
            audio.add(c.getString(1));
            audio.add(c.getString(2));
        }
        c.close();
        return audio;
    }
}
