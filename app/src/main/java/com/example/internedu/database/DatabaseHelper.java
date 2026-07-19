package com.example.internedu.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.example.internedu.models.Application;
import java.util.ArrayList;
import com.example.internedu.models.User;

import androidx.annotation.Nullable;

public class DatabaseHelper extends SQLiteOpenHelper {

    // Database Name
    private static final String DATABASE_NAME = "InternEdu.db";

    // Database Version
    private static final int DATABASE_VERSION = 3;

    // ===========================
    // Users Table
    // ===========================

    public static final String TABLE_USERS = "users";

    public static final String COL_ID = "id";
    public static final String COL_NAME = "name";
    public static final String COL_EMAIL = "email";
    public static final String COL_PASSWORD = "password";
    public static final String COL_MOBILE = "mobile";

    // ===========================
    // Applications Table
    // ===========================

    public static final String TABLE_APPLICATIONS = "applications";

    public static final String COL_APP_ID = "app_id";
    public static final String COL_JOB_TITLE = "job_title";
    public static final String COL_COMPANY = "company";
    public static final String COL_LOCATION = "location";
    public static final String COL_APPLICANT_NAME = "applicant_name";
    public static final String COL_APPLICANT_EMAIL = "applicant_email";
    public static final String COL_APPLICANT_MOBILE = "applicant_mobile";
    public static final String COL_STATUS = "status";


    public DatabaseHelper(@Nullable Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        String CREATE_TABLE = "CREATE TABLE " + TABLE_USERS + " ("
                + COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_NAME + " TEXT, "
                + COL_EMAIL + " TEXT UNIQUE, "
                + COL_PASSWORD + " TEXT, "
                + COL_MOBILE + " TEXT)";


        db.execSQL(CREATE_TABLE);

        // Applications Table
        String CREATE_APPLICATION_TABLE =
                "CREATE TABLE " + TABLE_APPLICATIONS + " ("
                        + COL_APP_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                        + COL_JOB_TITLE + " TEXT, "
                        + COL_COMPANY + " TEXT, "
                        + COL_LOCATION + " TEXT, "
                        + COL_APPLICANT_NAME + " TEXT, "
                        + COL_APPLICANT_EMAIL + " TEXT, "
                        + COL_APPLICANT_MOBILE + " TEXT, "
                        + COL_STATUS + " TEXT)";

        db.execSQL(CREATE_APPLICATION_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_APPLICATIONS);

        onCreate(db);
    }

    // ===========================
    // Insert New User
    // ===========================

    public boolean insertUser(
            String name,
            String email,
            String password,
            String mobile
    )
    {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();

        values.put(COL_NAME, name);
        values.put(COL_EMAIL, email);
        values.put(COL_PASSWORD, password);
        values.put(COL_MOBILE, mobile);

        long result = db.insert(TABLE_USERS, null, values);

        db.close();

        return result != -1;
    }

    // ===========================
    // Check Email
    // ===========================

    public boolean checkEmail(String email) {

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM " + TABLE_USERS + " WHERE " + COL_EMAIL + "=?",
                new String[]{email}
        );

        boolean exists = cursor.getCount() > 0;

        cursor.close();
        db.close();

        return exists;
    }

    // ===========================
    // Check Login
    // ===========================

    public boolean checkLogin(String email, String password) {

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM " + TABLE_USERS
                        + " WHERE " + COL_EMAIL + "=? AND "
                        + COL_PASSWORD + "=?",
                new String[]{email, password}
        );

        boolean success = cursor.getCount() > 0;

        cursor.close();
        db.close();

        return success;
    }

    // ===========================
    // Get User Name
    // ===========================

    public String getUserName(String email) {

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT " + COL_NAME + " FROM "
                        + TABLE_USERS + " WHERE "
                        + COL_EMAIL + "=?",
                new String[]{email}
        );

        String name = "";

        if (cursor.moveToFirst()) {
            name = cursor.getString(0);
        }

        cursor.close();
        db.close();

        return name;
    }

    // ===========================
    // Insert Application
    // ===========================

    public boolean insertApplication(String title,
                                     String company,
                                     String location,
                                     String name,
                                     String email,
                                     String mobile) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();

        values.put(COL_JOB_TITLE, title);
        values.put(COL_COMPANY, company);
        values.put(COL_LOCATION, location);
        values.put(COL_APPLICANT_NAME, name);
        values.put(COL_APPLICANT_EMAIL, email);
        values.put(COL_APPLICANT_MOBILE, mobile);
        values.put(COL_STATUS, "Applied");

        long result = db.insert(TABLE_APPLICATIONS, null, values);

        return result != -1;
    }

    public ArrayList<Application> getAllApplications() {

        ArrayList<Application> applicationList = new ArrayList<>();

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM " + TABLE_APPLICATIONS,
                null
        );

        if (cursor.moveToFirst()) {

            do {

                Application application = new Application(

                        cursor.getInt(
                                cursor.getColumnIndexOrThrow(COL_APP_ID)
                        ),

                        cursor.getString(
                                cursor.getColumnIndexOrThrow(COL_JOB_TITLE)
                        ),

                        cursor.getString(
                                cursor.getColumnIndexOrThrow(COL_COMPANY)
                        ),

                        cursor.getString(
                                cursor.getColumnIndexOrThrow(COL_LOCATION)
                        ),

                        cursor.getString(
                                cursor.getColumnIndexOrThrow(COL_APPLICANT_NAME)
                        ),

                        cursor.getString(
                                cursor.getColumnIndexOrThrow(COL_APPLICANT_EMAIL)
                        ),

                        cursor.getString(
                                cursor.getColumnIndexOrThrow(COL_APPLICANT_MOBILE)
                        ),

                        cursor.getString(
                                cursor.getColumnIndexOrThrow(COL_STATUS)
                        )
                );

                applicationList.add(application);

            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();

        return applicationList;
    }

    // ===========================
    // Delete Application
    // ===========================

    public boolean deleteApplication(int appId) {

        SQLiteDatabase db = this.getWritableDatabase();

        int result = db.delete(
                TABLE_APPLICATIONS,
                COL_APP_ID + "=?",
                new String[]{String.valueOf(appId)}
        );

        db.close();

        return result > 0;
    }


    // ===========================
// Update Application Status
// ===========================

    public boolean updateApplicationStatus(int appId, String status) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(COL_STATUS, status);

        int result = db.update(
                TABLE_APPLICATIONS,
                values,
                COL_APP_ID + "=?",
                new String[]{String.valueOf(appId)}
        );

        db.close();

        return result > 0;
    }
    // ===========================
// Get All Users
// ===========================

    public ArrayList<User> getAllUsers() {

        ArrayList<User> userList = new ArrayList<>();

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM " + TABLE_USERS,
                null
        );

        if (cursor.moveToFirst()) {

            do {

                User user = new User(

                        cursor.getInt(
                                cursor.getColumnIndexOrThrow(COL_ID)
                        ),

                        cursor.getString(
                                cursor.getColumnIndexOrThrow(COL_NAME)
                        ),

                        cursor.getString(
                                cursor.getColumnIndexOrThrow(COL_EMAIL)
                        )

                );

                userList.add(user);

            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();

        return userList;
    }
    // ===========================
// Delete User
// ===========================

    public boolean deleteUser(int id) {

        SQLiteDatabase db = this.getWritableDatabase();

        int result = db.delete(
                TABLE_USERS,
                COL_ID + "=?",
                new String[]{String.valueOf(id)}
        );

        db.close();

        return result > 0;

    }
    // ===========================
// Total Users
// ===========================

    public int getTotalUsers() {

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM " + TABLE_USERS,
                null
        );

        int count = cursor.getCount();

        cursor.close();
        db.close();

        return count;
    }

// ===========================
// Total Applications
// ===========================

    public int getTotalApplications() {

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM " + TABLE_APPLICATIONS,
                null
        );

        int count = cursor.getCount();

        cursor.close();
        db.close();

        return count;
    }

// ===========================
// Accepted Applications
// ===========================

    public int getAcceptedApplications() {

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM " + TABLE_APPLICATIONS +
                        " WHERE " + COL_STATUS + "=?",
                new String[]{"Accepted"}
        );

        int count = cursor.getCount();

        cursor.close();
        db.close();

        return count;
    }

// ===========================
// Rejected Applications
// ===========================

    public int getRejectedApplications() {

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM " + TABLE_APPLICATIONS +
                        " WHERE " + COL_STATUS + "=?",
                new String[]{"Rejected"}
        );

        int count = cursor.getCount();

        cursor.close();
        db.close();

        return count;
    }
    // ===========================
// Update Profile
// ===========================

    public boolean updateProfile(
            String name,
            String email,
            String mobile
    ){

        SQLiteDatabase db = this.getWritableDatabase();


        ContentValues values = new ContentValues();

        values.put(COL_NAME, name);
        values.put(COL_EMAIL, email);
        values.put(COL_MOBILE, mobile);



        int result = db.update(
                TABLE_USERS,
                values,
                COL_EMAIL + "=?",
                new String[]{email}
        );


        db.close();


        return result > 0;

    }

    // ===========================
// Update Password
// ===========================

    public boolean updatePassword(
            String email,
            String newPassword
    ){

        SQLiteDatabase db = this.getWritableDatabase();


        ContentValues values = new ContentValues();

        values.put(COL_PASSWORD, newPassword);



        int result = db.update(
                TABLE_USERS,
                values,
                COL_EMAIL + "=?",
                new String[]{email}
        );


        db.close();


        return result > 0;

    }
    // ===========================
// Check Old Password
// ===========================

    public boolean checkOldPassword(
            String email,
            String password
    ){

        SQLiteDatabase db =
                this.getReadableDatabase();


        Cursor cursor = db.rawQuery(

                "SELECT * FROM " + TABLE_USERS +
                        " WHERE " + COL_EMAIL +
                        "=? AND " +
                        COL_PASSWORD +
                        "=?",

                new String[]{
                        email,
                        password
                }

        );


        boolean result =
                cursor.getCount() > 0;


        cursor.close();

        db.close();


        return result;

    }
}

