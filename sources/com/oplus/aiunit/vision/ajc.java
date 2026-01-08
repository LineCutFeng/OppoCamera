package com.oplus.aiunit.vision;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Transaction;
import androidx.room.Update;
import java.util.ArrayList;
import java.util.List;

/* compiled from: MediaDataDao.kt */
@Dao
/* loaded from: classes7.dex */
public interface ajc {
    @Update
    void a(List<gjc> list);

    @Query("DELETE FROM andes_index_status WHERE gallery_id IN (:galleryIds)")
    void b(List<Integer> list);

    @Query("SELECT * FROM andes_index_status WHERE gallery_id in (:galleryIds)")
    ArrayList c(ArrayList arrayList);

    @Transaction
    void d(List<gjc> list);

    @Insert(onConflict = 1)
    void e(List<gjc> list);

    @Query("SELECT * FROM andes_index_status")
    ArrayList getAll();
}
