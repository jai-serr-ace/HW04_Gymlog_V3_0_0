package com.example.hw04_gymlog_v300.Database;


import android.content.Context;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;
import androidx.sqlite.db.SupportSQLiteDatabase;

import com.example.hw04_gymlog_v300.Database.entities.GymLog;
import com.example.hw04_gymlog_v300.Database.entities.User;
import com.example.hw04_gymlog_v300.Database.typeConverters.LocalDateTypeConverter;
import com.example.hw04_gymlog_v300.MainActivity;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@TypeConverters(LocalDateTypeConverter.class)
@Database(entities = {GymLog.class, User.class}, version = 4, exportSchema = true)
public abstract class GymLogDatabase extends RoomDatabase {

    public static final String USER_TABLE = "user_table";
    private static final String DATABASE_NAME = "GymLog_database";

    public static final String GYM_LOG_TABLE = "gymLogTable";

    private static volatile GymLogDatabase INSTANCE;
    private static final int NUMBER_OF_THREADS = 4;
    public static final ExecutorService databaseWriteExecutor = Executors.newFixedThreadPool(NUMBER_OF_THREADS);

    static GymLogDatabase getDatabase(final Context context){
        if(INSTANCE == null){
            synchronized (GymLogDatabase.class){
                if(INSTANCE == null){
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                            GymLogDatabase.class, DATABASE_NAME).fallbackToDestructiveMigration()
                            .addCallback(addDefaultValues).build();
                }
            }
        }
        return INSTANCE;
    }

    private static final RoomDatabase.Callback addDefaultValues = new RoomDatabase.Callback(){
        @Override
        public void onOpen(@NonNull SupportSQLiteDatabase db) {
            super.onOpen(db);
            databaseWriteExecutor.execute(() -> {
                GymLogDatabase database = INSTANCE;
                if (database != null) {
                    UserDAO dao = database.userDAO();
                    if (dao.getUserByUsernameSync("admin1") == null) {
                        User admin = new User("admin1", "admin1");
                        admin.setAdmin(true);
                        dao.insert(admin);
                        Log.i(MainActivity.TAG, "ADMIN1 INSERTED!");
                    }
                    if (dao.getUserByUsernameSync("testuser1") == null) {
                        User testUser1 = new User("testuser1", "testuser1");
                        dao.insert(testUser1);
                        Log.i(MainActivity.TAG, "TESTUSER1 INSERTED!");
                    }
                }
            });
        }

        @Override
        public void onCreate(@NonNull SupportSQLiteDatabase db) {
            super.onCreate(db);
            Log.i(MainActivity.TAG, "DATABASE CREATED!");
        }};
    public abstract GymLogDAO gymLogDAO();

    public abstract UserDAO userDAO();
}
