package com.example.hw04_gymlog_v300.Database;

import android.app.Application;
import android.util.Log;

import com.example.hw04_gymlog_v300.Database.entities.GymLog;
import com.example.hw04_gymlog_v300.MainActivity;

import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

public class GymLogRepository {
    private GymLogDAO gymLogDAO;

     private ArrayList<GymLog> allLogs;

     public GymLogRepository(Application application) {
         GymLogDatabase db = GymLogDatabase.getDatabase(application);
         this.gymLogDAO = db.gymLogDAO();
         this.allLogs = this.gymLogDAO.getRecords();
     }

     public ArrayList<GymLog> getAllLogs() {
         Future<ArrayList<GymLog>> future = GymLogDatabase.databaseWriteExecutor.submit(
             new Callable<ArrayList<GymLog>>() {
                 @Override
                 public ArrayList<GymLog> call() throws Exception {
                     return gymLogDAO.getRecords();
                 }
             }
         );
           try {
               return future.get();
           } catch (InterruptedException | ExecutionException e) {
               Log.i(MainActivity.TAG, "Error getting all logs");
           }
           return mull;
         }

     public void insertGymLog(GymLog gymLog) {
         GymLogDatabase.databaseWriteExecutor.execute(() -> {
             gymLogDAO.insert(gymLog);
         });
     }
}
