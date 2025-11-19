package com.example.db_in_as;


import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class DbHelper extends SQLiteOpenHelper {

    private static String DB_NAME = "products.db";
    private static String DB_LOCATE;
    private static final int DB_VERSION = 1;
    private Context myContext;
    public  DbHelper(Context context){
        super(context, DB_NAME, null, DB_VERSION);
        myContext = context;
        DB_LOCATE = context.getApplicationInfo().dataDir + "/databases/";
        copyDB();
    }

    private boolean checkDB(){
        File file=new File(DB_LOCATE+DB_NAME);
        return file.exists();
    }

    private void copyDBFile() throws IOException {
        InputStream inputStream = myContext.getAssets().open(DB_NAME);
        OutputStream outputStream = new FileOutputStream(DB_LOCATE+DB_NAME);
        byte[] buffer = new byte[1024];
        int length;
        while ((length=inputStream.read(buffer))>0){
            outputStream.write(buffer,0,length);
        }
        outputStream.flush();
        outputStream.close();
        inputStream.close();
    }

    private void copyDB(){
        if(!checkDB()){
            File dbDir = new File(DB_LOCATE);
            if (!dbDir.exists()) {
                dbDir.mkdirs();
            }

            this.getReadableDatabase();
            try{
                copyDBFile();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

    }
}
