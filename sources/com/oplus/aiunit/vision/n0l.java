package com.oplus.aiunit.vision;

import androidx.room.Dao;
import androidx.room.Query;
import androidx.room.Transaction;
import com.oplus.gallery.videoeditorpage.resource.room.bean.SongItem;
import java.util.ArrayList;

/* compiled from: SongDao.kt */
@Dao
/* loaded from: classes11.dex */
public interface n0l extends aqk<SongItem> {
    @Query("DELETE FROM resource_song WHERE song_id IN (:ids)")
    @Transaction
    int a(ArrayList arrayList);

    @Query("SELECT * FROM resource_song ORDER BY position ASC")
    ArrayList c();

    @Query("SELECT * FROM resource_song WHERE song_id = :id")
    SongItem getItem(String str);
}
