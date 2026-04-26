package com.example.hw04_gymlog_v300.Database;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

import android.content.Context;

import androidx.room.Room;
import androidx.test.core.app.ApplicationProvider;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import com.example.hw04_gymlog_v300.Database.entities.GymLog;
import com.example.hw04_gymlog_v300.Database.entities.User;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.annotation.Config;

import java.util.List;

@RunWith(AndroidJUnit4.class)
@Config(sdk = {33}, manifest = Config.NONE)
public class ExampleUnitTest {
    private GymLogDAO gymLogDAO;
    private UserDAO userDAO;
    private GymLogDatabase db;

    @Before
    public void createDb() {
        Context context = ApplicationProvider.getApplicationContext();
        // Use an in-memory database for testing.
        db = Room.inMemoryDatabaseBuilder(context, GymLogDatabase.class)
                .allowMainThreadQueries()
                .build();
        gymLogDAO = db.gymLogDAO();
        userDAO = db.userDAO();
    }

    @After
    public void closeDb() {
        if (db != null) {
            db.close();
        }
    }

    @Test
    public void testUserAndGymLogFlow() {
        // 1. Essential Test: User Insertion
        User user = new User("TestUser", "password123");
        userDAO.insert(user);
        
        User retrievedUser = userDAO.getUserByUsernameSync("TestUser");
        assertNotNull("User should be saved and retrievable", retrievedUser);
        int userId = retrievedUser.getId();

        // 2. Essential Test: GymLog Insertion linked to User
        GymLog gymlog = new GymLog("Squat", 225.0, 5, userId);
        gymLogDAO.insert(gymlog);
        
        List<GymLog> logs = gymLogDAO.getRecordsByUserId(userId);
        
        // Assertions for essential data
        assertEquals("Should have exactly 1 log", 1, logs.size());
        assertEquals("Exercise name should match", "Squat", logs.get(0).getExercise());
        assertEquals("User ID should match", userId, logs.get(0).getUserId());
    }
}
