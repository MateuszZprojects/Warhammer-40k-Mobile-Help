package com.mz.projektwh40k;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;

public class BazaDanych extends SQLiteOpenHelper {

    private static final int DATABASE_VERSION = 1;
    private static final String DATABASE_NAME = "lista_wynikow";
    private static final String TABLE_ARTICLES = "baza_wynikow";
    private static final String KEY_ID = "id";
    private static final String KEY_NAME1 = "name1";
    private static final String KEY_NAME2 = "name2";
    private static final String KEY_SCORE1 = "score1";
    private static final String KEY_SCORE2 = "score2";
    private static final String KEY_TIME = "time";
    private static final String KEY_NR_LIST = "nr_list";

    public BazaDanych(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_CONTACTS_TABLE = "CREATE TABLE " + BazaDanych.TABLE_ARTICLES + "("+
                BazaDanych.KEY_ID + " INTEGER PRIMARY KEY AUTOINCREMENT," +
                BazaDanych.KEY_NAME1 + " TEXT,"+
                BazaDanych.KEY_NAME2 + " TEXT,"+
                BazaDanych.KEY_SCORE1 + " TEXT,"+
                BazaDanych.KEY_SCORE2 + " TEXT,"+
                BazaDanych.KEY_TIME + " TEXT,"+
                BazaDanych.KEY_NR_LIST+" INTEGER"+ ")";
        db.execSQL(CREATE_CONTACTS_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ARTICLES);
        onCreate(db);
    }

    public void dodajWynik(Wynik wynik, int nrListy) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(KEY_NAME1, wynik.getPlayer1_name());
        values.put(KEY_NAME2, wynik.getPlayer2_name());
        values.put(KEY_SCORE1, wynik.getPlayer1_score());
        values.put(KEY_SCORE2, wynik.getPlayer2_score());
        values.put(KEY_TIME, wynik.getTime());
        values.put(KEY_NR_LIST, nrListy);
        //db.insert(TABLE_ARTICLES, null, values);
        db.insertOrThrow(TABLE_ARTICLES, null, values);
        db.close();
    }

    public void deleteWynik(Wynik wynik, int id, int nrListy) {

        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_ARTICLES, KEY_ID + " = ? and " + KEY_NR_LIST + " =?", new String[]{String.valueOf(id), "" + nrListy});
        db.close();
    }

    public void deleteLastRow()
    {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_ARTICLES, null, null, null, null, null, null);

        if(cursor.moveToLast()) {
            @SuppressLint("Range") String rowId = cursor.getString(cursor.getColumnIndex(KEY_ID));

            db.delete(TABLE_ARTICLES, KEY_ID + "=?",  new String[]{rowId});
        }
        db.close();
    }

    public long getRowCount(){
        SQLiteDatabase db = this.getReadableDatabase();
        long i= DatabaseUtils.queryNumEntries(db, "lista_zakupow");
        return i;
    }

    public ArrayList getAllRecords(int nrListy) {
        SQLiteDatabase db = this.getReadableDatabase();
        ArrayList<String> dane = new ArrayList<>();
        Cursor cursor = db.query(TABLE_ARTICLES, null, KEY_NR_LIST + "=?",
                new String[]{String.valueOf(nrListy)}, null, null, null, null);
        if (cursor.moveToFirst() && cursor.getCount() >= 1) {
        int nr = 1;
        do {
            boolean check = false;
            if (cursor.getInt(2) > 1)
                check = true;
            dane.add(cursor.getString(5) + " | " + cursor.getString(3) + "-" + cursor.getString(4) + " | " + cursor.getString(1) + "-" + cursor.getString(2));
            nr++;
        } while (cursor.moveToNext());
        return dane;
        }
        else{
            String error = "Brak danych";
            dane.add(error);
            return dane;
        }
    }
}