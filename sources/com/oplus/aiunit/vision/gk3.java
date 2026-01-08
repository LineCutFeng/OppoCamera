package com.oplus.aiunit.vision;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Transaction;

/* compiled from: CloudKeyValueDao.java */
@Dao
/* loaded from: classes6.dex */
public interface gk3 {
    @Query("select cloudvalue from CloudKeyValue where cloudkey=:key")
    @Transaction
    String a(String str);

    @Query("delete from CloudKeyValue where cloudkey LIKE :prefix || '%'")
    @Transaction
    int b(String str);

    @Insert(onConflict = 1)
    long c(fk3 fk3);
}
