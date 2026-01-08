package com.oplus.aiunit.vision;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.ArrayList;
import java.util.List;

/* compiled from: AndesPrivateDao.kt */
@Dao
/* loaded from: classes7.dex */
public interface ou0 {
    @Insert(onConflict = 1)
    void b(List<j4i> list);

    @Query("DELETE FROM andes_private_entry WHERE type = :type AND value = :value AND literal = :literal")
    void c(String str, String str2, String str3);

    @Query("SELECT * FROM andes_private_entry")
    ArrayList getAll();
}
