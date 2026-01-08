package com.oplus.aiunit.vision;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Transaction;
import java.util.ArrayList;

/* compiled from: CloudTransferRecordEntityDao.java */
@Dao
/* loaded from: classes6.dex */
public interface sv3 {
    @Query("DELETE FROM CloudTransferRecordEntity")
    @Transaction
    int a();

    @Query("UPDATE CloudTransferRecordEntity SET data=:setData, success_count=:setSuccessCount, fail_count=:setFailCount WHERE _key=:key ")
    @Transaction
    int b(int i, int i2, long j, String str);

    @Insert(onConflict = 1)
    void c(rv3 rv3);

    @Query("SELECT * FROM CloudTransferRecordEntity WHERE _key=:key ")
    @Transaction
    ArrayList d(String str);

    @Query("DELETE FROM CloudTransferRecordEntity WHERE data < :expiredTime ")
    @Transaction
    int e(long j);
}
