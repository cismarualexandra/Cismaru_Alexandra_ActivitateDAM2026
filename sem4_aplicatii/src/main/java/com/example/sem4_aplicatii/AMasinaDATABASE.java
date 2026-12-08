package com.example.sem4_aplicatii;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities ={AMasina.class}, version = 1, exportSchema = false )
public abstract class AMasinaDATABASE extends RoomDatabase {

     public abstract AMasinaDAO masinaDAO();
    private static AMasinaDATABASE instanta;

    public static synchronized AMasinaDATABASE getInstance(Context context) {

        if(instanta == null){
            instanta = Room.databaseBuilder(context.getApplicationContext(), AMasinaDATABASE.class, "masini_DataBAse" )
                    .allowMainThreadQueries().build();
        }
        return instanta;
    }

}
