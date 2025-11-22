package com.example.imaginedragonsfanapp;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class DataBaseSqlite extends SQLiteOpenHelper {
    private static final String DATABASENAME = "score.db";
    private static final String TABLE_RECORD = "tblscore";
    private static final int DATABASEVERSION = 1;

    private static final String COLUMN_ID = "Id";
    private static final String COLUMN_NAME = "Name";
    private static final String COLUMN_PASSWORD = "Password";
    private static final String COLUMN_SCORE = "Score";
    private static final String COLUMN_EMAIL = "Email";

    private static final String CREATE_TABLE_CUSTOMER = "CREATE TABLE IF NOT EXISTS " +
            TABLE_RECORD + "(" +
            COLUMN_ID + " INTEGER PRIMARY KEY," +
            COLUMN_NAME + " TEXT," +
            COLUMN_PASSWORD + " TEXT," +
            COLUMN_SCORE + " INTEGER," +
            COLUMN_EMAIL + " TEXT );";




    private SQLiteDatabase dataBase;

    public DataBaseSqlite(@Nullable Context context) {
        super(context, DATABASENAME, null, DATABASEVERSION);

    }

    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
        sqLiteDatabase.execSQL(CREATE_TABLE_CUSTOMER);//build the database
    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {
        sqLiteDatabase.execSQL("DROP TABLE IF EXISTS " + TABLE_RECORD);
        onCreate(sqLiteDatabase);
    }

    public boolean CreateRecord(String name,String password, String email)
    {
        dataBase = getWritableDatabase();//access to write in database
        ContentValues values = new ContentValues();
        values.put(COLUMN_NAME,name);//put in names' column the new record's name
        values.put(COLUMN_PASSWORD,password);
        values.put(COLUMN_SCORE,0);//first user starts with score of 0
        values.put(COLUMN_EMAIL,email);
        dataBase.insert(TABLE_RECORD,null,values);//get unique id for the new record
        dataBase.close();

        return true;//user created successfully
    }
    public void DeleteRecord(long id)
    {
        dataBase = getWritableDatabase();//access to write in database
        dataBase.delete(TABLE_RECORD,COLUMN_ID + " = ?", new String[]{String.valueOf(id)});
        dataBase.close();
    }
    public void DeleteAllRecords()
    {
        dataBase = getWritableDatabase();//access to write in database
        dataBase.execSQL("delete from "+ TABLE_RECORD);
        dataBase.close();
    }
    public boolean CheckUsername(String username)
    {
        dataBase = getReadableDatabase();
        Cursor cursor = dataBase.rawQuery(
                "SELECT * from tblscore where Name = ?",new String[] {username});
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }
    public boolean CheckEmail(String email, String username)
    {//checks emails with coraltion to username
        dataBase = getReadableDatabase();
        Cursor cursor = dataBase.rawQuery(
                "SELECT * from tblscore where Email = ? and Name = ?",new String[] {email,username});
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }
    public boolean ChangePassword(String username, String newpassword)
    {//changes password in coralation to username
        dataBase = getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(COLUMN_PASSWORD,newpassword);
        long result = dataBase.update(TABLE_RECORD,contentValues,"Name = ?",new String[] {username});
        return result != -1;
    }
    public boolean CheckUsernamePassword(String username, String password)
    {
        dataBase = getReadableDatabase();
        Cursor cursor = dataBase.rawQuery(
                "SELECT * from tblscore where Name = ? and Password = ?",new String[] {username, password});
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }
    public void setScore(int score, String username)
    {
        dataBase = getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(COLUMN_SCORE,score);
        dataBase.update(TABLE_RECORD,contentValues,"Name = ?",new String[] {username});
    }
    @SuppressLint("Range")
    public Cursor getScore(String username)
    {
        dataBase = getReadableDatabase();
        Cursor cursor = dataBase.rawQuery(
                "SELECT * from tblscore where Name = ?",new String[] {username});
        if(cursor.getCount() > 0 )
            return cursor;
        else
            return null;
    }
}
