package com.oplus.aiunit.vision;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Transaction;
import com.heytap.cloudkit.libcommon.db.track.CloudTrackEntity;
import java.util.ArrayList;
import java.util.List;

/* compiled from: CloudTrackDao.java */
@Dao
/* loaded from: classes6.dex */
public interface gv3 {
    @Query("select count(track_id) from CloudTrackEntity")
    @Transaction
    int a();

    @Delete
    int b(List<CloudTrackEntity> list);

    @Insert(onConflict = 1)
    long c(CloudTrackEntity cloudTrackEntity);

    @Query("select * from CloudTrackEntity where track_type =:trackType limit :limit")
    @Transaction
    ArrayList d(int i, int i2);
}
