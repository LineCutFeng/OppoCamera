package com.oplus.aiunit.vision;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Transaction;
import java.util.ArrayList;
import java.util.List;

/* compiled from: CloudSliceFileDao.java */
@Dao
/* loaded from: classes6.dex */
public interface wq3 {
    @Query("SELECT COUNT(*) FROM CloudSliceFile")
    @Transaction
    int a();

    @Query("DELETE FROM CloudSliceFile")
    @Transaction
    int b();

    @Query("delete from CloudSliceFile  where file_task_id=:fileTaskId")
    @Transaction
    int d(long j);

    @Query("update CloudSliceFile set status=:setStatus, error_code=:setErrorCode, error_msg=:setErrorMsg where file_task_id=:fileTaskId")
    @Transaction
    int e(int i, long j);

    @Query("update CloudSliceFile set status=:setStatus, error_code=:setErrorCode, error_msg=:setErrorMsg where file_task_id=:fileTaskId AND status =:failStatus")
    @Transaction
    int f(int i, long j, int i2);

    @Query("SELECT * FROM CloudSliceFile WHERE file_task_id=:fileTaskId ORDER BY number ASC")
    @Transaction
    ArrayList g(long j);

    @Query("update CloudSliceFile set status=:setStatus, error_code=:setErrorCode, error_msg=:setErrorMsg where file_task_id=:fileTaskId AND number=:sliceNumber")
    @Transaction
    int h(int i, int i2, long j, int i3, String str);

    @Query("update CloudSliceFile set status=:setStatus, error_code=:setErrorCode, error_msg=:setErrorMsg where file_task_id=:fileTaskId AND (status =:failStatus or status =:runningStatus)")
    @Transaction
    int i(long j, int i, int i2, int i3);

    @Query("update CloudSliceFile set status=:setStatus where file_task_id=:fileTaskId AND number=:sliceNumber")
    @Transaction
    int j(int i, int i2, long j);

    @Insert(onConflict = 1)
    void k(List<vq3> list);
}
