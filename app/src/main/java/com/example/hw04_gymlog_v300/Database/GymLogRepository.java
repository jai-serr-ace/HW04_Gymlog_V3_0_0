package com.example.hw04_gymlog_v300.Database;

import android.app.Application;
import android.util.Log;

import com.example.hw04_gymlog_v300.Database.entities.GymLog;
import com.example.hw04_gymlog_v300.Database.entities.User;
import com.example.hw04_gymlog_v300.MainActivity;

import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

public class GymLogRepository {
    private GymLogDAO gymLogDAO;
    private UserDAO userDAO;

     private ArrayList<GymLog> allLogs;

     private GymLogRepository(Application application) {
         GymLogDatabase db = GymLogDatabase.getDatabase(application);
         this.gymLogDAO = db.gymLogDAO();
         this.userDAO = db.userDAO();
         this.allLogs = (ArrayList<GymLog>) this.gymLogDAO.getRecords();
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

     public ArrayList<GymLog> getAllLogs() {
         Future<ArrayList<GymLog>> future = GymLogDatabase.databaseWriteExecutor.submit(
             new Callable<ArrayList<GymLog>>() {
                 @Override
                 public ArrayList<GymLog> call() throws Exception {
                     return (ArrayList<GymLog>) gymLogDAO.getRecords();
                 }
             }
         );
           try {
               return future.get();
           } catch (InterruptedException | ExecutionException e) {
               Log.i(MainActivity.TAG, "Error getting all logs");
           }
           return null;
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

    public User getUserByUsername(String username) {
         Future<User> future = GymLogDatabase.databaseWriteExecutor.submit(
                 new Callable<User>() {
                     @Override
                     public User call() throws Exception {
                         return userDAO.getUserByUsername(username);

                     }
                 });
         try {
             return future.get();
         } catch (InterruptedException | ExecutionException e) {
             Log.i(MainActivity.TAG, "Error getting user");
         }
         return null;

    }
}
