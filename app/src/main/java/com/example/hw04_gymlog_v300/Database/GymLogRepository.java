package com.example.hw04_gymlog_v300.Database;

import android.app.Application;
import android.util.Log;

import androidx.lifecycle.LiveData;

import com.example.hw04_gymlog_v300.Database.entities.GymLog;
import com.example.hw04_gymlog_v300.Database.entities.User;
import com.example.hw04_gymlog_v300.MainActivity;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

public class GymLogRepository {
    private GymLogDAO gymLogDAO;
    private UserDAO userDAO;

     private List<GymLog> allLogs;

     private GymLogRepository(Application application) {
         GymLogDatabase db = GymLogDatabase.getDatabase(application);
         this.gymLogDAO = db.gymLogDAO();
         this.userDAO = db.userDAO();
         this.allLogs = this.gymLogDAO.getRecords();
     }

     public static GymLogRepository getRepository(Application application){
         Future<GymLogRepository> future = GymLogDatabase.databaseWriteExecutor.submit(
                 new Callable<GymLogRepository>() {
                     @Override
                     public GymLogRepository call() throws Exception {
                         return new GymLogRepository(application);
                     }
                 }
         );
         try {
             return future.get();
         } catch (InterruptedException | ExecutionException e) {
             Log.i(MainActivity.TAG, "Error getting repository");
         }
         return null;
     }

     public List<GymLog> getAllLogs() {
         Future<List<GymLog>> future = GymLogDatabase.databaseWriteExecutor.submit(
             new Callable<List<GymLog>>() {
                 @Override
                 public List<GymLog> call() throws Exception {
                     return gymLogDAO.getRecords();
                 }
             }
         );
           try {
               return future.get();
           } catch (InterruptedException | ExecutionException e) {
               Log.i(MainActivity.TAG, "Error getting all logs");
           }
           return new ArrayList<>();
         }

     public void insertGymLog(GymLog gymLog) {
         GymLogDatabase.databaseWriteExecutor.execute(() -> {
             gymLogDAO.insert(gymLog);
         });
     }

    public void insertUser(User... user) {
        GymLogDatabase.databaseWriteExecutor.execute(() -> {
            userDAO.insert(user);
        });
    }

    public LiveData<User> getUserByUsername(String username) {
        return userDAO.getUserByUsername(username);
    }

    public LiveData<User> getUserById(int userId) {
        return userDAO.getUserByUserId(userId);
    }

    public LiveData<List<GymLog>> getAllLogsByUserIdLiveData(int userId) {
        return gymLogDAO.getRecordsByUserIdLiveData(userId);
    }

    public ArrayList<GymLog> getAllLogsByUserId(int userId) {
        Future<ArrayList<GymLog>> future = GymLogDatabase.databaseWriteExecutor.submit(
                new Callable<ArrayList<GymLog>>() {
                    @Override
                    public ArrayList<GymLog> call() throws Exception {
                        return (ArrayList<GymLog>) gymLogDAO.getRecordsByUserId(userId);
                    }
                }
        );
        try {
            return future.get();
        } catch (InterruptedException | ExecutionException e) {
            Log.i(MainActivity.TAG, "Error getting all logs");
        }
        return new ArrayList<>();
    }
}
