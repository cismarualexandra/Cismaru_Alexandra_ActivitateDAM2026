package com.example.sem4_aplicatii;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface AMasinaDAO {
    @Insert
    void insert(AMasina masina);

    @Query("SELECT * FROM masini")
    List<AMasina> getAll();


    @Query("SELECT * FROM masini WHERE noua = :noua ")
    List<AMasina> getByNoua(boolean noua);

}
