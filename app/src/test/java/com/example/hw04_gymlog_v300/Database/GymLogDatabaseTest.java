package com.example.hw04_gymlog_v300.Database;

import android.content.Context;

import androidx.room.Room;
import androidx.test.core.app.ApplicationProvider;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.After;
import org.junit.Before;
import org.junit.runner.RunWith;

import java.io.IOException;

@RunWith(AndroidJUnit4.class)
public class GymLogDatabaseTest {
    private GymLogDAO gymLogDAO;
    private UserDAO userDAO;
    private GymLogDatabase db;

    @Before
    public void createDb() {
        Context context = ApplicationProvider.getApplicationContext();
        // Use an in-memory database for testing as the information is not persisted.
        db = Room.inMemoryDatabaseBuilder(context, GymLogDatabase.class)
                .allowMainThreadQueries()
                .build();
        gymLogDAO = db.gymLogDAO();
        userDAO = db.userDAO();
    }

    @After
    public void closeDb() throws IOException {
        db.close();
    }
}
