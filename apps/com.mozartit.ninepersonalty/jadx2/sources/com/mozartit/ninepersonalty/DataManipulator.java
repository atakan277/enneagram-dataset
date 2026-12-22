package com.mozartit.ninepersonalty;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteStatement;

/* JADX INFO: loaded from: classes2.dex */
public class DataManipulator {
    private static final String DATABASE_NAME = "ninepersonalty.db";
    private static final int DATABASE_VERSION = 1;
    private static final String INSERT = "insert into rate_status (ID,status) values (?,?)";
    static final String TABLE_NAME = "rate_status";
    private static Context context;
    static SQLiteDatabase db;
    private SQLiteStatement insertStmt;

    public DataManipulator(Context context2) {
        context = context2;
        SQLiteDatabase writableDatabase = new OpenHelper(context).getWritableDatabase();
        db = writableDatabase;
        this.insertStmt = writableDatabase.compileStatement(INSERT);
    }

    public long insert(String str, String str2) {
        this.insertStmt.bindString(1, str);
        this.insertStmt.bindString(2, str2);
        return this.insertStmt.executeInsert();
    }

    public String selectRec() {
        String str;
        Cursor cursorRawQuery = db.rawQuery("SELECT ID, status FROM rate_status", null);
        cursorRawQuery.moveToFirst();
        if (cursorRawQuery.getCount() != 0) {
            str = cursorRawQuery.getString(0) + cursorRawQuery.getString(1);
        } else {
            str = "empty";
        }
        if (cursorRawQuery != null && !cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return str;
    }

    public String selectAll() {
        Cursor cursorRawQuery = db.rawQuery("SELECT ID, status FROM rate_status", null);
        String strValueOf = String.valueOf(cursorRawQuery.getCount());
        cursorRawQuery.close();
        return strValueOf;
    }

    public void delete(int i) {
        db.delete(TABLE_NAME, null, null);
    }

    private static class OpenHelper extends SQLiteOpenHelper {
        OpenHelper(Context context) {
            super(context, DataManipulator.DATABASE_NAME, (SQLiteDatabase.CursorFactory) null, 1);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.execSQL("CREATE TABLE rate_status (ID INTEGER PRIMARY KEY, status TEXT)");
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS rate_status");
            onCreate(sQLiteDatabase);
        }
    }
}
