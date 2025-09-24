package com.example.kinetichomefit;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBHelper extends SQLiteOpenHelper {

    // Database name and version
    public static final String DBNAME = "KineticHomeFit.db";
    private static final int DATABASE_VERSION = 1;

    // Table and columns for users
    public static final String TABLE_USERS = "users";
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_NAME = "name";
    public static final String COLUMN_EMAIL = "email";
    public static final String COLUMN_PASSWORD = "password";
    public static final String COLUMN_PROFILE_IMAGE = "profile_image";
    public static final String COLUMN_AGE = "age";
    public static final String COLUMN_WEIGHT = "weight";

    // Table and columns for progress tracking
    public static final String TABLE_PROGRESS = "progress";
    public static final String COLUMN_DATE = "date";
    public static final String COLUMN_WORKOUT_TYPE = "workout_type";
    public static final String COLUMN_DURATION = "duration";
    public static final String COLUMN_CALORIES_BURNED = "calories_burned";

    public DBHelper(Context context) {
        super(context, DBNAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Create users table
        String CREATE_USERS_TABLE = "CREATE TABLE " + TABLE_USERS + "("
                + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COLUMN_NAME + " TEXT, "
                + COLUMN_EMAIL + " TEXT, "
                + COLUMN_PASSWORD + " TEXT, "
                + COLUMN_AGE + " TEXT, "
                + COLUMN_WEIGHT + " TEXT, "
                + COLUMN_PROFILE_IMAGE + " BLOB)";
        db.execSQL(CREATE_USERS_TABLE);

        // Create progress table
        String CREATE_PROGRESS_TABLE = "CREATE TABLE " + TABLE_PROGRESS + "("
                + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COLUMN_EMAIL + " TEXT, "
                + COLUMN_DATE + " TEXT, "
                + COLUMN_WORKOUT_TYPE + " TEXT, "
                + COLUMN_DURATION + " TEXT, "
                + COLUMN_CALORIES_BURNED + " TEXT)";
        db.execSQL(CREATE_PROGRESS_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PROGRESS);
        onCreate(db);
    }

    // Insert a new user
    public Boolean insertUser(String name, String email, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_NAME, name);
        values.put(COLUMN_EMAIL, email);
        values.put(COLUMN_PASSWORD, password);
        long result = db.insert(TABLE_USERS, null, values);
        return result != -1;
    }

    // Get user by email and password (for login)
    public Cursor getUserByEmailAndPassword(String email, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_USERS + " WHERE email = ? AND password = ?", new String[]{email, password});
    }

    // Get user profile by email
    public Cursor getUserProfile(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT name, age, weight, profile_image FROM " + TABLE_USERS + " WHERE email = ?", new String[]{email});
    }

    // Get user progress by email
    public Cursor getUserProgress(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT date, workout_type, duration, calories_burned FROM " + TABLE_PROGRESS + " WHERE email = ?", new String[]{email});
    }

    // Update user profile information
    public boolean updateUserProfile(String email, String name, String age, String weight, byte[] image) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_NAME, name);
        values.put(COLUMN_AGE, age);
        values.put(COLUMN_WEIGHT, weight);
        values.put(COLUMN_PROFILE_IMAGE, image);
        long result = db.update(TABLE_USERS, values, "email = ?", new String[]{email});
        return result != -1;
    }

    // Check login credentials (for user authentication)
    public Boolean checkUser(String email, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_USERS + " WHERE email = ? AND password = ?", new String[]{email, password});
        return cursor.getCount() > 0;
    }
}
